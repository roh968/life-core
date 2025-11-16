package com.life_core.entity;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class SurrenderValue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long surrenderId; // PK

    private Long policyId; // 계약 참조 (가정: Policy MS에서 가져온 ID)

    // 금액 관련 필드는 정밀도를 위해 BigDecimal 사용
    private BigDecimal reserveValue; // 책임준비금
    private BigDecimal surrenderValue; // 최종 해약환급금
    private BigDecimal expenseDeduction; // 해지공제액
    private BigDecimal totalPaidPremium; // 총 납입 보험료 (환급률 계산용)
    private BigDecimal resultRate; // 해지환급률 (퍼센트)

    private LocalDateTime calcCompletedAt = LocalDateTime.now();

    public SurrenderValue(Long policyId, BigDecimal totalPaidPremium) {
        this.policyId = policyId;
        this.totalPaidPremium = totalPaidPremium;
    }
}