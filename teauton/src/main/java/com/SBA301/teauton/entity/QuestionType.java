package com.SBA301.teauton.entity;

import com.SBA301.teauton.util.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "question_types")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionType extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;
}
