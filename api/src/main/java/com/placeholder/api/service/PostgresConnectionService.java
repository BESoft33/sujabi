package com.placeholder.api.service;

import com.placeholder.extensions.postgresql.PostgresConnection;
import com.placeholder.extensions.postgresql.PostgresConnector;
import com.placeholder.api.dto.ConnectionRequest;
import com.placeholder.api.dto.PostgresConnectionResponse;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
public class PostgresConnectionService implements ConnectionService {

    private final PostgresConnector connector;

    public PostgresConnectionService(PostgresConnector connector) {
        this.connector = connector;
    }

    @Override
    public String getVendor() {
        return "postgres";
    }

    @Override
    public PostgresConnectionResponse test(ConnectionRequest request) {

        PostgresConnection config = PostgresConnection.builder()
                .mode(request.getMode() != null
                        ? PostgresConnection.Mode.valueOf(request.getMode().toUpperCase())
                        : PostgresConnection.Mode.PARAMS)
                .jdbcUrl(request.getJdbcUrl())
                .host(request.getHost())
                .port(request.getPort() != null ? request.getPort() : 5432)
                .database(request.getDatabase())
                .username(request.getUsername())
                .password(request.getPassword())
                .extra(request.getProperties() != null ? request.getProperties() : new HashMap<>())
                .build();

        try {
            boolean success = connector.testConnection(config);

            return PostgresConnectionResponse.builder()
                    .success(success)
                    .message(success ? "Connection successful" : "Connection failed")
                    .build();

        } catch (Exception e) {
            return PostgresConnectionResponse.builder()
                    .success(false)
                    .message(getRootCause(e))
                    .build();
        }
    }

    private String getRootCause(Throwable e) {
        while (e.getCause() != null) {
            e = e.getCause();
        }
        return e.getMessage();
    }
}
