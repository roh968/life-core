package com.life_core.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    private String name;
    private String residentRegNum; // 주민번호 (가상)

    public Customer(String name, String residentRegNum) {
        this.name = name;
        this.residentRegNum = residentRegNum;
    }
}