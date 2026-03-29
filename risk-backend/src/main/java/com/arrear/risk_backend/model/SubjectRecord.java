package com.arrear.risk_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "subject_records")
public class SubjectRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subjectName;

    private double attendancePercentage;

    private double internalMarks;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;
}