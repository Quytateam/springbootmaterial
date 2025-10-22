package com.Management.springbootmaterial.model.request;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChangePasswordRequest {

    private long userId;

    private String email;

    private String oldPassword;

    private String newPassword;

    private String newPasswordConfirm;
    
}
