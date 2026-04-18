package com.placeholder.api.abstracts;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.util.Date;

@EntityListeners(AuditingEntityListener.class)
@MappedSuperclass
public abstract class AbstractEntity extends AbstractPersist<Long> {

    @JsonIgnore
    @Getter
    @Setter(AccessLevel.PROTECTED)
    @CreatedDate
    @Temporal(TemporalType.TIMESTAMP)
    private Date created = new Date();

    @JsonIgnore
    @Getter
    @Setter(AccessLevel.PROTECTED)
    @LastModifiedDate
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastModified;

    @Version
    private Long version = 1L;


    @JsonIgnore
    @Override
    public boolean isNew() {
        return super.isNew();
    }

    @Override
    public void setId(Long id) {
        super.setId(id);
    }

    @PrePersist
    public void prePersist() {
        this.lastModified = new Date();
    }


}