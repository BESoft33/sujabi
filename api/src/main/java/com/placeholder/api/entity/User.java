package com.placeholder.api.entity;

import com.placeholder.api.abstracts.AbstractEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "users", indexes = {
        @Index(name = "ux_users_username", columnList = "username", unique = true),
        @Index(name = "ix_users_email", columnList = "email")
})
public class User extends AbstractEntity {

    @Column(nullable = false, unique = true, length = 150)
    private String username;

    @Column(length = 320)
    private String email;

    @Column(name = "display_name", length = 200)
    private String displayName;

    @Column(name = "status", length = 32, nullable = false)
    private String status = "ACTIVE";

    /**
     * Optional: link to external identity provider id (OIDC/SAML).
     */
    @Column(name = "external_id", length = 256)
    private String externalId;

    /**
     * Branches the user is explicitly a member of (optional).
     */
    @ManyToMany
    @JoinTable(name = "user_branches",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "branch_id"),
            indexes = {@Index(name = "ix_user_branches_user", columnList = "user_id"),
                    @Index(name = "ix_user_branches_branch", columnList = "branch_id")})
    private Set<Branch> branches = new HashSet<>();

    /**
     * Tenant memberships (flags like tenant admin).
     */
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<UserTenantMembership> memberships = new HashSet<>();
}