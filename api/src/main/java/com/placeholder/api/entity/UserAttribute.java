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
@Table(name = "user_attributes", indexes = {
        @Index(name = "ix_user_attributes_user", columnList = "user_id")
})
public class UserAttribute extends AbstractEntity {

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "attr_key", nullable = false, length = 128)
    private String key;

    @Column(name = "attr_value", length = 1024)
    private String value;
}