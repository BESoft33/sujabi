package com.placeholder.api.service;

import com.placeholder.api.dto.ConnectionRequest;
import com.placeholder.api.dto.PostgresConnectionResponse;

public interface ConnectionService {

    String getVendor();

    PostgresConnectionResponse test(ConnectionRequest request);
}
