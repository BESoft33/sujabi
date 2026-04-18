package com.placeholder.api.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "db_connections")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DatabaseConnectionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    /* -------- Metadata -------- */
    @Column(nullable = false)
    private String name; // user-friendly name

    @Column(nullable = false)
    private String vendor; // POSTGRES, MYSQL, MONGODB, etc.

    @Column(nullable = false)
    private String mode; // URL or PARAMS

    /* -------- Common Auth -------- */
    private String username;

    private String password;

    /* -------- URL Mode -------- */
    @Column(length = 2000)
    private String jdbcUrl;

    /* -------- PARAMS Mode (Core Fields) -------- */
    private String host;

    private Integer port;

    private String database;

    /* -------- Flexible Config -------- */
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "db_connection_properties", joinColumns = @JoinColumn(name = "connection_id"))
    @MapKeyColumn(name = "property_key")
    @Column(name = "property_value", length = 2000)
    @Builder.Default
    private Map<String, String> properties = new HashMap<>();

    /* -------- Audit -------- */
    private Long createdAt;

    private Long updatedAt;
}
