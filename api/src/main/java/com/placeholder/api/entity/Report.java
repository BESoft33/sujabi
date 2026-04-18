package com.placeholder.api.entity;

import com.placeholder.api.abstracts.AbstractEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "reports", indexes = {
        @Index(name = "ix_reports_owner", columnList = "owner_user_id")
})
public class Report extends AbstractEntity {

    @Column(name = "name", nullable = false, length = 512)
    private String name;

    @ManyToOne
    @JoinColumn(name = "owner_user_id")
    private User owner;

    @Lob
    @Column(name = "sql_template", nullable = false)
    private String sqlTemplate;

    @Lob
    @Column(name = "params_schema")
    private String paramsSchema; // JSON schema as text

    @Column(name = "safe_mode", nullable = false)
    private boolean safeMode = true;

    @OneToMany(mappedBy = "report", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<ReportVersion> versions = new HashSet<>();

    @OneToMany(mappedBy = "report", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<ReportScope> scopes = new HashSet<>();
}