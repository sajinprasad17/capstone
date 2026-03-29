package com.arrear.risk_backend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.arrear.risk_backend.model.SubjectRecord;

public interface SubjectRecordRepository extends JpaRepository<SubjectRecord, Long> {
    List<SubjectRecord> findByStudentId(Long studentId);
}
