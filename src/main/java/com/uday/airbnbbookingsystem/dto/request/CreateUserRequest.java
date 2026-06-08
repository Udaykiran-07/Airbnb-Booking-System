package com.uday.airbnbbookingsystem.dto.request;

import com.uday.airbnbbookingsystem.enums.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateUserRequest {

    @NotBlank
    private String name;

    @Email
    private String email;

    private UserRole role;
}