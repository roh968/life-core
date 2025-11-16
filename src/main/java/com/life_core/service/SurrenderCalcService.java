package com.life_core.service;
import java.math.BigDecimal;
import java.math.RoundingMode;

import com.life_core.entity.SurrenderValue;
import com.life_core.repository.SurrenderValueRepository;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SurrenderCalcService {

    private final SurrenderValueRepository repository;

    // 실제로는 Policy MS에서 계약 정보를 가져와야 함
    // 여기서는 간단한 더미 로직으로 책임준비금과 공제액을 가정하여 계산합니다.
    public SurrenderValue calculateSurrenderValue(Long policyId, BigDecimal totalPaid) {

        // 1. 책임준비금 산출 (가정: 총 납입액의 90%가 쌓였음)
        BigDecimal reserveValue = totalPaid.multiply(new BigDecimal("0.90"));

        // 2. 미상각 신계약비 (해지공제액) 산출 (가정: 총 납입액의 15%를 공제)
        BigDecimal expenseDeduction = totalPaid.multiply(new BigDecimal("0.15"));

        // 3. 최종 해약환급금 = 책임준비금 - 해지공제액
        BigDecimal surrenderValue = reserveValue.subtract(expenseDeduction);

        // 4. 해지환급률 계산 (환급금 / 총 납입액 * 100)
        BigDecimal resultRate = surrenderValue
                .divide(totalPaid, 4, RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"));

        // 결과 객체 생성 및 저장
        SurrenderValue result = new SurrenderValue(policyId, totalPaid);
        result.setReserveValue(reserveValue);
        result.setExpenseDeduction(expenseDeduction);
        result.setSurrenderValue(surrenderValue);
        result.setResultRate(resultRate);

        return repository.save(result);
    }

    public SurrenderValue getLatestResult(Long policyId) {
        return repository.findTopByPolicyIdOrderByCalcCompletedAtDesc(policyId)
                .orElse(null);
    }
}