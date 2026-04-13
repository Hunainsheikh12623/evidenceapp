package com.project.evidenceapp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "court_submissions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourtSubmission {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "submission_id")
    private Integer submissionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evidence_id")
    private Evidence evidence;

    @Column(name = "court_name", length = 100)
    private String courtName;

    @Column(name = "submission_date")
    private LocalDate submissionDate;
}
