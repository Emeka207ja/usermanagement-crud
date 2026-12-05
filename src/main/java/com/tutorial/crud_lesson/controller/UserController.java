package com.tutorial.crud_lesson.controller;

import com.tutorial.crud_lesson.dto.request.CreateUserDto;
import com.tutorial.crud_lesson.dto.response.OperationResponse;
import com.tutorial.crud_lesson.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/auth")
public class UserController {

    private final UserService userService;

    @PostMapping("/user")
    public ResponseEntity<OperationResponse> createUser(@RequestBody @Valid CreateUserDto request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        userService.createUser(request)
                );
    }
}
