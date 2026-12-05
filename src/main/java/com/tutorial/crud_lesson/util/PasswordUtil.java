package com.tutorial.crud_lesson.util;

import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class PasswordUtil {

    public static String encodePassword(String password) {
        return Base64.getEncoder()
                .encodeToString(password.getBytes(StandardCharsets.UTF_8));
    }

    public static String decodePassword(String encodedPassword) {
        byte[] decodedBytes = Base64.getDecoder().decode(encodedPassword);
        return new String(decodedBytes, StandardCharsets.UTF_8);
    }
}
