package com.placeholder.extensions;

import com.placeholder.extensions.postgresql.PostgresConnection;

public interface DatabaseConnector<T> {

    String getVendor();

    boolean testConnection(T config) throws Exception;
}
