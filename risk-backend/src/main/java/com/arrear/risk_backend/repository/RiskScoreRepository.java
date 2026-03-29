package com.arrear.risk_backend.repository;

import com.arrear.risk_backend.model.RiskScore;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RiskScoreRepository extends JpaRepository<RiskScore, Long> {
    List<RiskScore> findByStudentId(Long studentId);
}