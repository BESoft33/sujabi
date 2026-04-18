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
@Table(name = "acl_entries", indexes = {
        @Index(name = "ix_acl_resource", columnList = "resource_type, resource_id")
})
public class AclEntry extends AbstractEntity {

    @Column(name = "resource_type", nullable = false, length = 128)
    private String resourceType;

    @Column(name = "resource_id", nullable = false, length = 256)
    private String resourceId;

    @Column(name = "principal_type", nullable = false, length = 32)
    private String principalType; // USER, ROLE, GROUP

    @Column(name = "principal_id", nullable = false, length = 64)
    private String principalId;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "acl_entry_actions", joinColumns = @JoinColumn(name = "acl_entry_id"))
    @Column(name = "action")
    private Set<String> actions = new HashSet<>(); // read, write, delete

    @Column(name = "allow_flag", nullable = false)
    private boolean allow = true;
}
