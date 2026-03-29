package com.arrear.risk_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "risk_scores")
public class RiskScore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subjectName;

    private String riskLevel;

    private String reason;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
}