package com.uday.airbnbbookingsystem.service;

import com.uday.airbnbbookingsystem.dto.request.CreateUserRequest;
import com.uday.airbnbbookingsystem.dto.response.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse createUser(
            CreateUserRequest request);

    List<UserResponse> getAllUsers();
}