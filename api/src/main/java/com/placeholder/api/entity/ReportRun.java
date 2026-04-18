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
@Table(name = "report_runs", indexes = {
        @Index(name = "ix_report_runs_report", columnList = "report_id"),
        @Index(name = "ix_report_runs_user", columnList = "user_id")
})
public class ReportRun extends AbstractEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "report_id", nullable = false)
    private Report report;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private Tenant tenant;

    @ManyToOne
    @JoinColumn(name = "branch_id")
    private Branch branch;

    @Lob
    @Column(name = "params")
    private String params; // JSON text

    @Lob
    @Column(name = "pdp_decision")
    private String pdpDecision; // JSON text

    @Column(name = "started_at")
    private Instant startedAt = Instant.now();

    @Column(name = "finished_at")
    private Instant finishedAt;

    @Column(name = "result_hash", length = 128)
    private String resultHash;
}