package com.placeholder.api.factory;

import com.placeholder.extensions.DatabaseConnector;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
@Component
public class ConnectorFactory {

    private final Map<String, DatabaseConnector<?>> connectors;

    public ConnectorFactory(List<DatabaseConnector<?>> connectorList) {
        this.connectors = connectorList.stream()
                .collect(Collectors.toMap(
                        c -> c.getVendor().toUpperCase(),
                        c -> c
                ));
    }

    public DatabaseConnector<?> get(String vendor) {
        DatabaseConnector<?> connector = connectors.get(vendor.toUpperCase());

        if (connector == null) {
            throw new IllegalArgumentException("Unsupported vendor: " + vendor);
        }

        return connector;
    }
}
