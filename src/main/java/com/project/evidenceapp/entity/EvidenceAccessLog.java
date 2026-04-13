package com.project.evidenceapp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "evidence_access_log")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EvidenceAccessLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "log_id")
    private Integer logId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evidence_id")
    private Evidence evidence;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "access_time")
    @Builder.Default
    private LocalDateTime accessTime = LocalDateTime.now();

    @Column(name = "action_type", length = 50)
    private String actionType;
}
