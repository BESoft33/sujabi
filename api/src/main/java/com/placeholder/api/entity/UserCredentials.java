package com.placeholder.api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Table(name = "user_credentials")
public class UserCredentials extends AbstractEntity {

    @OneToOne(optional = false)
    @JoinColumn(name = "user_id", unique = true, nullable = false)
    private User user;

    @Column(name = "auth_provider", nullable = false, length = 64)
    private String authProvider; // local, oidc, saml, ldap

    @JsonIgnore
    @Column(name = "password_hash", length = 1024)
    private String passwordHash;

    @Column(name = "last_password_change")
    private Instant lastPasswordChange;
}