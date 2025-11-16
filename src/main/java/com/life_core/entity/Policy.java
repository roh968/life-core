package com.life_core.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
public class Policy {
    @Id
    private Long policyId; // 계약 ID는 Customer ID와 동일하게 설정하여 1:1 매핑 (단순화)

    private String productCode; // 상품 코드
    private String productName; // 상품명
    private LocalDate contractDate; // 계약 체결일
    private BigDecimal monthlyPremium; // 월 납입 보험료
    private int contractPeriodYears; // 계약 기간 (년)
    private BigDecimal totalPaidPremium; // 현재까지 총 납입 보험료

    public Policy(Long policyId, String productCode, String productName, LocalDate contractDate, BigDecimal monthlyPremium, int contractPeriodYears, BigDecimal totalPaidPremium) {
        this.policyId = policyId;
        this.productCode = productCode;
        this.productName = productName;
        this.contractDate = contractDate;
        this.monthlyPremium = monthlyPremium;
        this.contractPeriodYears = contractPeriodYears;
        this.totalPaidPremium = totalPaidPremium;
    }
}