package com.placeholder.api.dto;

import com.placeholder.extensions.postgresql.PostgresConnection;
import lombok.Data;

@Data
public class PostgresConnectionRequest {

    private String host;
    private Integer port = 5432;
    private String database;
    private String username;
    private String password;
    private String jdbcUrl;
    private PostgresConnection.Mode mode = PostgresConnection.Mode.PARAMS;

    private Boolean ssl;
}
