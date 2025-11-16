package com.life_core.init;

import com.life_core.entity.Policy;
import com.life_core.repository.PolicyRepository;
import com.life_core.entity.Customer;
import com.life_core.entity.Policy;
import com.life_core.repository.CustomerRepository;
import com.life_core.repository.PolicyRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;


//CommandLineRunner를 구현하는 클래스를 만들어 애플리케이션 시작 시 DB에 초기 데이터를 자동으로 삽입
@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final PolicyRepository policyRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("✅ H2 데이터베이스 초기 고객 및 계약 데이터 로딩 시작...");

        // 1. 고객 데이터 (T_CUSTOMER)
        Customer c1 = new Customer("김한화", "901010-1234567");
        Customer c2 = new Customer("이생명", "850520-2345678");
        Customer c3 = new Customer("박코어", "780101-1111111");

        customerRepository.saveAll(Arrays.asList(c1, c2, c3));

        // 2. 계약 데이터 (T_POLICY) - Customer ID와 Policy ID를 동일하게 설정하여 간소화

        // 김한화 고객 (Policy ID: 1, 5년 납입, 총 3년 경과)
        Policy p1 = new Policy(
                c1.getCustomerId(),
                "LIFECORE-001",
                "New 라이프 저축연금보험",
                LocalDate.of(2022, 11, 1),
                new BigDecimal("500000"), // 월 50만원
                10, // 계약 기간 10년
                new BigDecimal("18000000") // 50만원 * 36개월 (3년 경과 가정)
        );

        // 이생명 고객 (Policy ID: 2, 7년 납입, 총 1년 경과)
        Policy p2 = new Policy(
                c2.getCustomerId(),
                "LIFECORE-002",
                "장기 안심 저축보험",
                LocalDate.of(2024, 11, 1),
                new BigDecimal("1000000"), // 월 100만원
                5, // 계약 기간 5년
                new BigDecimal("12000000") // 100만원 * 12개월 (1년 경과 가정)
        );

        // 박코어 고객 (Policy ID: 3, 단기납, 3년 납입 완료)
        Policy p3 = new Policy(
                c3.getCustomerId(),
                "LIFECORE-003",
                "3년 만기 확정금리 상품",
                LocalDate.of(2021, 1, 1),
                new BigDecimal("300000"),
                3, // 계약 기간 3년
                new BigDecimal("10800000") // 30만원 * 36개월 (납입 완료 가정)
        );

        policyRepository.saveAll(Arrays.asList(p1, p2, p3));

        System.out.println("✅ 초기 데이터 로딩 완료. 고객 3명, 계약 3건 생성.");
    }
}