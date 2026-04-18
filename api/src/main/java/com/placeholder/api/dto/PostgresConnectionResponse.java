package com.placeholder.api.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PostgresConnectionResponse {
    private boolean success;
    private String message;
}
