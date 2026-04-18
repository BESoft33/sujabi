package com.placeholder.api.config;

import com.placeholder.api.service.ConnectionService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Configuration
public class ConnectionServiceRegistry {

    @Bean
    public Map<String, ConnectionService> connectionServiceMap(List<ConnectionService> services) {
        return services.stream()
                .collect(Collectors.toMap(
                        s -> s.getVendor().toLowerCase(),
                        s -> s
                ));
    }
}
