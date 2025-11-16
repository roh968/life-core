package com.life_core.controller;
import java.math.BigDecimal;
import java.util.Map;

import com.life_core.entity.Policy;
import com.life_core.repository.CustomerRepository;
import com.life_core.repository.PolicyRepository;
import com.life_core.service.SurrenderCalcService;
import com.life_core.entity.SurrenderValue;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class SurrenderCalcController {

    private final SurrenderCalcService service;
    private final CustomerRepository customerRepository;
    private final PolicyRepository policyRepository;

    // 초기 화면 로드 및 고객 리스트 전달
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("results", null);
        // DataLoader에서 H2에 넣은 초기 고객 리스트를 화면에 표시하기 위해 전달
        model.addAttribute("customers", customerRepository.findAll());
        return "calc";
    }

    // API: 고객 이름/주민번호로 계약 조회
    @GetMapping("/api/search-policy")
    @ResponseBody
    public Policy searchPolicy(
            @RequestParam String name,
            @RequestParam String residentRegNum) {

        // 1. CustomerRepository를 통해 이름/주민번호로 고객 ID를 찾음
        // 2. PolicyRepository를 통해 고객 ID(Policy ID)로 계약 정보를 찾음
        // flatMap을 사용하여 Optional<Customer>에서 Optional<Policy>를 효율적으로 추출
        return customerRepository.findByNameAndResidentRegNum(name, residentRegNum)
                .flatMap(customer -> policyRepository.findByPolicyId(customer.getCustomerId()))
                .orElse(null);
    }

    // API: 해약환급금 산출 요청 처리 (기존 로직 유지)
    @PostMapping("/api/calculate")
    @ResponseBody
    public SurrenderValue calculate(@RequestBody Map<String, Object> payload) {
        Long policyId = Long.valueOf(payload.get("policyId").toString());
        BigDecimal totalPaid = new BigDecimal(payload.get("totalPaidPremium").toString());

        return service.calculateSurrenderValue(policyId, totalPaid);
    }

    // API: 산출 결과 조회 (기존 로직 유지)
    @GetMapping("/api/result/{policyId}")
    @ResponseBody
    public SurrenderValue getResult(@PathVariable Long policyId) {
        return service.getLatestResult(policyId);
    }
}