package com.placeholder.api.dto;

import lombok.Data;

import java.util.Map;

@Data
public class ConnectionRequest {

    private String mode; // URL or PARAMS

    private String jdbcUrl;

    private String host;
    private Integer port;
    private String database;

    private String username;
    private String password;

    private Map<String, String> properties;
}
