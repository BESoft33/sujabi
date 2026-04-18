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
@Table(name = "branches", indexes = {
        @Index(name = "ix_branches_tenant", columnList = "tenant_id")
})
public class Branch extends AbstractEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "tenant_id", nullable = false)
    private Tenant tenant;

    @Column(name = "code", length = 128)
    private String code;

    @Column(name = "name", length = 256)
    private String name;

    @Column(name = "region", length = 128)
    private String region;
}