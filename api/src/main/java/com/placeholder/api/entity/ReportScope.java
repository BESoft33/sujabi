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
@Table(name = "report_scopes", indexes = {
        @Index(name = "ix_report_scopes_report", columnList = "report_id")
})
public class ReportScope extends AbstractEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "report_id", nullable = false)
    private Report report;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant; // nullable => global

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch; // nullable

    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role; // nullable

    @Lob
    @Column(name = "filter_template")
    private String filterTemplate; // SQL fragment or JSON expression

    @Column(name = "priority")
    private Integer priority = 100;
}