package com.tutorial.crud_lesson.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateUserDto {
    @NotNull(message = "please provide email")
    @NotEmpty(message = "please provide email")
    @Email(message = "please provide a valid email")
    private String email;
    @NotNull(message = "please provide firstname")
    @NotEmpty(message = "please provide firstname")
    private String firstname;
    @NotNull(message = "please provide lastname")
    @NotEmpty(message = "please provide lastname")
    private String lastname;
    @NotNull(message = "please provide state")
    @NotEmpty(message = "please provide state")
    private String state;
    @NotNull(message = "please provide password")
    @Size(min = 5,max = 100,message = "password must not be less than 8 characters and not greater than 100 characters")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).+$",
            message = "Password must contain at least one uppercase letter and one special character"
    )
    private String password;
}
