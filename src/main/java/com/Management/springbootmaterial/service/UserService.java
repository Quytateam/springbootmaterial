package com.Management.springbootmaterial.service;

import com.Management.springbootmaterial.model.request.ChangePasswordRequest;
import com.Management.springbootmaterial.model.request.CreateUserRequest;
import com.Management.springbootmaterial.model.request.LoginRequest;
import com.Management.springbootmaterial.model.response.UserInfoResponse;

public interface UserService {
    void registerUser(CreateUserRequest request);

    UserInfoResponse loginUser(LoginRequest request);

    void changePassword(ChangePasswordRequest request);
}