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
@Table(name = "permissions", uniqueConstraints = {
        @UniqueConstraint(name = "uk_permissions_tenant_name", columnNames = {"tenant_id", "name"})
}, indexes = {
        @Index(name = "ix_permissions_tenant", columnList = "tenant_id")
})
public class Permission extends AbstractEntity {

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant; // null => global

    @Column(name = "name", nullable = false, length = 256)
    private String name; // e.g., report.read, report.manage

    @Column(name = "resource_pattern", length = 512)
    private String resourcePattern;

    @Column(name = "action", length = 64)
    private String action;

    @Column(name = "scope", length = 32)
    private String scope; // GLOBAL, TENANT, BRANCH
}