package com.life_core.repository;
import com.life_core.entity.SurrenderValue;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SurrenderValueRepository extends JpaRepository<SurrenderValue, Long> {
    Optional<SurrenderValue> findTopByPolicyIdOrderByCalcCompletedAtDesc(Long policyId);
}