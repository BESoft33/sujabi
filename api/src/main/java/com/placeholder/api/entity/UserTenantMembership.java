package com.placeholder.api.entity;

import com.placeholder.api.abstracts.AbstractEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "user_tenant_memberships", uniqueConstraints = {
        @UniqueConstraint(name = "uk_user_tenant", columnNames = {"user_id", "tenant_id"})
})
public class UserTenantMembership extends AbstractEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;

    @Column(name = "is_tenant_admin", nullable = false)
    private boolean tenantAdmin = false;

    @Column(name = "can_manage_users", nullable = false)
    private boolean canManageUsers = false;

    @Column(name = "joined_at")
    private Instant joinedAt = Instant.now();
}