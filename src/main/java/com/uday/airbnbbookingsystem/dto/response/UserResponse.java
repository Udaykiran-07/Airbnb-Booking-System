package com.uday.airbnbbookingsystem.dto.response;

import com.uday.airbnbbookingsystem.enums.UserRole;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private UserRole role;
}