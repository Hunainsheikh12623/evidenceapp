package com.project.evidenceapp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "evidence_status")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EvidenceStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "status_id")
    private Integer statusId;

    @Column(name = "status_name", nullable = false, length = 50)
    private String statusName;
}
