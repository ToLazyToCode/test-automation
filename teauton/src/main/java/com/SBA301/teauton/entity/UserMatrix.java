package com.SBA301.teauton.entity;

import com.SBA301.teauton.entity.constrants.MatrixRole;
import com.SBA301.teauton.util.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "user_matrix")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserMatrix extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "matrix_id")
    private Matrix matrix;

    @Enumerated(EnumType.STRING)
    private MatrixRole role;

    @Column(name = "assigned_date")
    private LocalDateTime assignedDate;
}
