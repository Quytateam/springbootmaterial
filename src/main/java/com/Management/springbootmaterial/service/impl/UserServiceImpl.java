package com.Management.springbootmaterial.service.impl;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException.BadRequest;

import com.Management.springbootmaterial.entities.ERole;
import com.Management.springbootmaterial.entities.Role;
import com.Management.springbootmaterial.entities.Users;
import com.Management.springbootmaterial.exception.BadRequestException;
import com.Management.springbootmaterial.model.request.ChangePasswordRequest;
import com.Management.springbootmaterial.model.request.CreateUserRequest;
import com.Management.springbootmaterial.model.request.LoginRequest;
import com.Management.springbootmaterial.model.response.UserInfoResponse;
import com.Management.springbootmaterial.repositories.RoleRepository;
import com.Management.springbootmaterial.repositories.UsersRepository;
import com.Management.springbootmaterial.security.service.UserDetailsImpl;
import com.Management.springbootmaterial.service.UserService;
import com.Management.springbootmaterial.untils.JwtUtils;

import jakarta.persistence.EntityManager;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @Override
    public void registerUser(CreateUserRequest request) {
        if (usersRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email is already taken");
        }
        // 🔐 Kiểm tra password và confirm
        if (!request.getPassword().equals(request.getPasswordConfirm())) {
            throw new BadRequestException("Passwords do not match");
        }

        Users user = new Users();
        user.setUsername(request.getUsername());
        user.setFirstname("");
        user.setEmail(request.getEmail());

        // ✅ Mã hóa mật khẩu tại đây
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        Set<String> strRoles = request.getRoles();
        Set<Role> roles = new HashSet<>();
        if (strRoles == null || strRoles.isEmpty()) {
            Role userRole = roleRepository.findByName(ERole.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
            roles.add(userRole);
        } else {
            strRoles.forEach(role -> {
                switch (role) {
                    case "admin":
                        Role adminRole = roleRepository.findByName(ERole.ROLE_ADMIN)
                            .orElseThrow(() -> new RuntimeException("Error: Role admin is not found."));
                        roles.add(adminRole);
                        break;
                    case "mod":
                        Role modRole = roleRepository.findByName(ERole.ROLE_MODERATOR)
                            .orElseThrow(() -> new RuntimeException("Error: Role mod is not found."));
                        roles.add(modRole);
                        break;
                    default:
                        Role userRole = roleRepository.findByName(ERole.ROLE_USER)
                            .orElseThrow(() -> new RuntimeException("Error: Role user is not found."));
                        roles.add(userRole);
                }
            });
        }
        user.setRoles(roles);
        user.setEnable(1);
        usersRepository.save(user);

    }

    @Override
    public UserInfoResponse loginUser(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
            )
        );
        // Trả về thông tin user
        SecurityContextHolder.getContext().setAuthentication(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();

        if (userDetails.getEnable() == 0) {
            throw new BadRequestException("User is disabled");
        }

            List<String> roles = userDetails.getAuthorities().stream()
                    .map(GrantedAuthority::getAuthority)
                    .collect(Collectors.toList());

            // 🔥 Gọi hàm tạo token có tiền tố "Bearer"
            String bearerToken = createBearerToken(userDetails);

            // Trả về đối tượng phản hồi
            return new UserInfoResponse(
                    userDetails.getId(),
                    userDetails.getUsername(),
                    userDetails.getEmail(),
                    roles,
                    bearerToken // ✅ thêm token luôn
            );
    }

    private String createBearerToken(UserDetailsImpl userDetails) {
        String token = jwtUtils.generateToken(userDetails);
        return "Bearer " + token;
    }

    @Override
    public void changePassword(ChangePasswordRequest request) {
        // Tìm user by email
        Users user = usersRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("User not found with email: " + request.getEmail()));

        // 2️⃣ Kiểm tra mật khẩu cũ (so sánh bằng PasswordEncoder)
        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
            throw new BadRequestException("Old password is incorrect");
        }
        // 🔐 Kiểm tra password và confirm
        if (!request.getNewPassword().equals(request.getNewPasswordConfirm())) {
            throw new BadRequestException("Passwords do not match");
        }
        // 3️⃣ Mã hóa mật khẩu mới và cập nhật
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        usersRepository.save(user);
    }
    
}
