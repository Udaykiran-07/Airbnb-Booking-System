package com.uday.airbnbbookingsystem.service.impl;

import com.uday.airbnbbookingsystem.dto.request.CreateUserRequest;
import com.uday.airbnbbookingsystem.dto.response.UserResponse;
import com.uday.airbnbbookingsystem.entity.User;
import com.uday.airbnbbookingsystem.repository.UserRepository;
import com.uday.airbnbbookingsystem.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserResponse createUser(
            CreateUserRequest request) {

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .role(request.getRole())
                .createdAt(LocalDateTime.now())
                .build();

        User saved = userRepository.save(user);

        log.info(
                "User Created - ID: {}, Email: {}",
                saved.getId(),
                saved.getEmail()
        );

        return UserResponse.builder()
                .id(saved.getId())
                .name(saved.getName())
                .email(saved.getEmail())
                .role(saved.getRole())
                .build();
    }
    @Override
    public List<UserResponse> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    private UserResponse mapToResponse(User user) {

        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }
}