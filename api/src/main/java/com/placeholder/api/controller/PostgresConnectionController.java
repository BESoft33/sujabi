package com.placeholder.api.controller;

import com.placeholder.api.dto.ConnectionRequest;
import com.placeholder.api.dto.PostgresConnectionResponse;
import com.placeholder.api.service.PostgresConnectionService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/connections")
public class PostgresConnectionController {

    private final PostgresConnectionService service;

    public PostgresConnectionController(PostgresConnectionService service) {
        this.service = service;
    }

    @PostMapping("/postgres/test")
    public PostgresConnectionResponse testPostgres(@RequestBody ConnectionRequest request) {
        return service.test(request);
    }

}
