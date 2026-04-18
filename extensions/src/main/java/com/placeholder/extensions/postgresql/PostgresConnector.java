package com.placeholder.extensions.postgresql;

import com.placeholder.extensions.DatabaseConnector;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.DriverManager;

@Component
public class PostgresConnector implements DatabaseConnector<PostgresConnection> {

    @Override
    public String getVendor() {
        return "POSTGRES";
    }

    @Override
    public boolean testConnection(PostgresConnection config) throws Exception {
        try (Connection conn = DriverManager.getConnection(
                config.toJdbcUrl(),
                config.getUsername(),
                config.getPassword()
        )) {
            return conn.isValid(2);
        }
    }
}
