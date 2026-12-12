package com.mcod.parkinglot.repository;

import com.mcod.parkinglot.entity.Billing;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillingRepository extends JpaRepository<Billing, Long> {
}
