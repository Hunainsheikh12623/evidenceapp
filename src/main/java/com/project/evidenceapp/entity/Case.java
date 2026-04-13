package com.project.evidenceapp.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "cases")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Case {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "case_id")
    private Integer caseId;

    @Column(name = "case_title", nullable = false, length = 200)
    private String caseTitle;

    @Column(name = "case_description", columnDefinition = "TEXT")
    private String caseDescription;

    @Column(name = "date_opened", nullable = false)
    private LocalDate dateOpened;

    @Column(name = "status", length = 50)
    @Builder.Default
    private String status = "OPEN";
}
