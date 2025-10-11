package com.SBA301.teauton.entity;

import com.SBA301.teauton.util.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "grades")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Grade extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subject_id")
    private Subject subject;

    @Column(name = "grade_level", nullable = false)
    private Integer gradeLevel;

    @Column(name = "grade_name", nullable = false)
    private String gradeName;

    @Column(columnDefinition = "TEXT")
    private String description;
}
