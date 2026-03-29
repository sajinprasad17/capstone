package com.arrear.risk_backend.controller;

import com.arrear.risk_backend.model.RiskScore;
import com.arrear.risk_backend.model.Student;
import com.arrear.risk_backend.model.SubjectRecord;
import com.arrear.risk_backend.repository.RiskScoreRepository;
import com.arrear.risk_backend.repository.StudentRepository;
import com.arrear.risk_backend.repository.SubjectRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/risk")
@CrossOrigin(origins = "*")
public class RiskScoreController {

    @Autowired
    private RiskScoreRepository riskScoreRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SubjectRecordRepository subjectRecordRepository;

    // CALCULATE risk for a student
    @GetMapping("/calculate/{studentId}")
    public ResponseEntity<?> calculateRisk(@PathVariable Long studentId) {

        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Student not found!");
        }

        Student student = studentOpt.get();
        List<SubjectRecord> subjects = subjectRecordRepository.findByStudentId(studentId);

        if (subjects.isEmpty()) {
            return ResponseEntity.badRequest().body("No subject records found!");
        }

        // Delete old risk scores for this student
        List<RiskScore> oldScores = riskScoreRepository.findByStudentId(studentId);
        riskScoreRepository.deleteAll(oldScores);

        List<RiskScore> riskScores = new ArrayList<>();

        for (SubjectRecord subject : subjects) {
            RiskScore risk = new RiskScore();
            risk.setStudent(student);
            risk.setSubjectName(subject.getSubjectName());

            boolean lowAttendance = subject.getAttendancePercentage() < 75;
            boolean lowMarks = subject.getInternalMarks() < 40;

            if (lowAttendance && lowMarks) {
                risk.setRiskLevel("HIGH");
                risk.setReason("Attendance " + subject.getAttendancePercentage() + "% and marks " + subject.getInternalMarks() + " are both below threshold");
            } else if (lowAttendance || lowMarks) {
                risk.setRiskLevel("MEDIUM");
                risk.setReason(lowAttendance
                        ? "Attendance " + subject.getAttendancePercentage() + "% is below 75%"
                        : "Internal marks " + subject.getInternalMarks() + " is below 40");
            } else {
                risk.setRiskLevel("LOW");
                risk.setReason("Attendance and marks are satisfactory");
            }

            riskScores.add(risk);
        }

        List<RiskScore> saved = riskScoreRepository.saveAll(riskScores);
        return ResponseEntity.ok(saved);
    }

    // GET risk scores for a student
    @GetMapping("/{studentId}")
    public ResponseEntity<?> getRisk(@PathVariable Long studentId) {
        List<RiskScore> scores = riskScoreRepository.findByStudentId(studentId);
        return ResponseEntity.ok(scores);
    }
}