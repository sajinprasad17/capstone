package com.arrear.risk_backend.controller;

import com.arrear.risk_backend.model.Student;
import com.arrear.risk_backend.model.SubjectRecord;
import com.arrear.risk_backend.repository.StudentRepository;
import com.arrear.risk_backend.repository.SubjectRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/subjects")
@CrossOrigin(origins = "*")
public class SubjectRecordController {

    @Autowired
    private SubjectRecordRepository subjectRecordRepository;

    @Autowired
    private StudentRepository studentRepository;

    // SUBMIT attendance & marks for a student
    // @PostMapping("/submit/{studentId}")
    // public ResponseEntity<?> submitSubjects(
    //         @PathVariable Long studentId,
    //         @RequestBody List<SubjectRecord> subjects) {

    //     Optional<Student> student = studentRepository.findById(studentId);
    //     if (student.isEmpty()) {
    //         return ResponseEntity.badRequest().body("Student not found!");
    //     }

    //     for (SubjectRecord subject : subjects) {
    //         subject.setStudent(student.get());
    //     }

    //     List<SubjectRecord> saved = subjectRecordRepository.saveAll(subjects);
    //     return ResponseEntity.ok(saved);
    // }

    @PostMapping("/submit/{studentId}")
    public ResponseEntity<?> submitSubjects(
        @PathVariable Long studentId,
        @RequestBody List<SubjectRecord> subjects) {

    Optional<Student> student = studentRepository.findById(studentId);
    if (student.isEmpty()) {
        return ResponseEntity.badRequest().body("Student not found!");
    }

    // Delete old records for this student before saving new ones
    List<SubjectRecord> oldRecords = subjectRecordRepository.findByStudentId(studentId);
    subjectRecordRepository.deleteAll(oldRecords);

    for (SubjectRecord subject : subjects) {
        subject.setStudent(student.get());
    }

    List<SubjectRecord> saved = subjectRecordRepository.saveAll(subjects);
    return ResponseEntity.ok(saved);
}

    // GET all subjects for a student
    @GetMapping("/{studentId}")
    public ResponseEntity<?> getSubjects(@PathVariable Long studentId) {
        List<SubjectRecord> records = subjectRecordRepository.findByStudentId(studentId);
        return ResponseEntity.ok(records);
    }
}