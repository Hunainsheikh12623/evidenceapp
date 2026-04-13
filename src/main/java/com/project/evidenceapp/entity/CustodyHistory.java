package com.project.evidenceapp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "custody_history")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustodyHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "custody_id")
    private Integer custodyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evidence_id", nullable = false)
    private Evidence evidence;

    // Fixed: FK to Users instead of plain VARCHAR
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "officer_id", nullable = false)
    private User officer;

    @Column(name = "transfer_date")
    @Builder.Default
    private LocalDateTime transferDate = LocalDateTime.now();

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;
}
