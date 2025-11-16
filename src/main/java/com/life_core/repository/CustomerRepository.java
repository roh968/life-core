package com.life_core.repository;

import com.life_core.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByNameAndResidentRegNum(String name, String residentRegNum);
}