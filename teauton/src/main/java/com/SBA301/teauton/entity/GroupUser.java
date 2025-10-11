package com.SBA301.teauton.entity;

import com.SBA301.teauton.entity.embeded.GroupUserId;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "group_user")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GroupUser implements Serializable {
    @EmbeddedId
    private GroupUserId id;

    @ManyToOne
    @MapsId("userId")
    private User user;

    @ManyToOne
    @MapsId("groupId")
    private Group group;

    @Column(name = "joined_at", nullable = false)
    private LocalDateTime joinedAt;
}
