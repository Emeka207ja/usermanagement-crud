package com.tutorial.crud_lesson.service;

import com.tutorial.crud_lesson.dto.request.CreateUserDto;
import com.tutorial.crud_lesson.dto.response.OperationResponse;

public interface UserService {
    OperationResponse createUser(CreateUserDto request);
}
