package com.Management.springbootmaterial.model.response;

import java.util.List;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserInfoResponse {
    private Long id;
    private String username;
    private String email;
    private List<String> roles;
    private String token; // 🔥 thêm token Bearer vào
}
