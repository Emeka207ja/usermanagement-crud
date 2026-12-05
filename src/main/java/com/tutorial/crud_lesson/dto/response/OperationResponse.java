package com.tutorial.crud_lesson.dto.response;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;
@Data
@Builder
public class OperationResponse {
    private String message;
    private UUID id;
}
