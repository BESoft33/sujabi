package com.placeholder.api.controller;

import com.placeholder.api.dto.ConnectionRequest;
import com.placeholder.api.dto.PostgresConnectionResponse;
import com.placeholder.api.service.ConnectionService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/connections")
public class ConnectionController {

    private final Map<String, ConnectionService> services;

    public ConnectionController(Map<String, ConnectionService> services) {
        this.services = services;
    }

    @PostMapping("/{vendor}/test")
    public PostgresConnectionResponse test(
            @PathVariable String vendor,
            @RequestBody ConnectionRequest request
    ) {
        ConnectionService service = services.get(vendor.toLowerCase());

        if (service == null) {
            throw new IllegalArgumentException("Unsupported vendor: " + vendor);
        }

        return service.test(request);
    }
}

