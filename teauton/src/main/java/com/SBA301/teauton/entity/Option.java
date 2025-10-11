package com.SBA301.teauton.entity;

import com.SBA301.teauton.util.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "options")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Option extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "question_id")
    private Question question;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String text;

    @Column(name = "is_correct", nullable = false)
    private Boolean isCorrect;

    @Column(name = "option_order", nullable = false)
    private Integer optionOrder;
}
