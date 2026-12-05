package com.tutorial.crud_lesson.service.impl;

import com.tutorial.crud_lesson.dto.request.CreateUserDto;
import com.tutorial.crud_lesson.dto.response.OperationResponse;
import com.tutorial.crud_lesson.exception.AccessDeniedException;
import com.tutorial.crud_lesson.model.User;
import com.tutorial.crud_lesson.repository.UserRepository;
import com.tutorial.crud_lesson.service.UserService;
import com.tutorial.crud_lesson.util.PasswordUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;


    @Override
    @Transactional
    public OperationResponse createUser(CreateUserDto request) {

        if (userRepository.existsByEmail(request.getEmail()))throw  new AccessDeniedException("Account already exist!");

        User user = User.builder()
                .email(request.getEmail())
                .firstname(request.getFirstname())
                .state(request.getState())
                .lastname(request.getLastname())
                .password(PasswordUtil.encodePassword(request.getPassword()))
                .build();

        User savedUser = userRepository.save(user);

        return OperationResponse.builder()
                .message("user created successfully!")
                .id(savedUser.getId())
                .build();
    }
}
