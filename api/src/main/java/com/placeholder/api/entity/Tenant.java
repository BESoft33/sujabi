package com.placeholder.api.entity;

import com.placeholder.api.abstracts.AbstractEntity;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "tenants", indexes = {
        @Index(name = "ux_tenants_code", columnList = "code", unique = true)
})
public class Tenant extends AbstractEntity {

    @Column(name = "code", nullable = false, unique = true, length = 128)
    private String code;

    @Column(name = "name", nullable = false, length = 256)
    private String name;

    @Column(name = "data_isolation_mode", length = 32)
    private String dataIsolationMode; // e.g., SHARED, SCHEMA, DB
}