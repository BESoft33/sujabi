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
@Table(name = "report_versions", indexes = {
        @Index(name = "ix_report_versions_report", columnList = "report_id")
})
public class ReportVersion extends AbstractEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "report_id", nullable = false)
    private Report report;

    @Column(name = "version_number", nullable = false)
    private Integer versionNumber;

    @Lob
    @Column(name = "sql_text", nullable = false)
    private String sqlText;

    @ManyToOne
    @JoinColumn(name = "created_by")
    private User createdBy;
}
