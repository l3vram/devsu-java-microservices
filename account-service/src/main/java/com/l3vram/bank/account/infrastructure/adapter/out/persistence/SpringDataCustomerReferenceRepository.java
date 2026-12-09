package com.l3vram.bank.account.infrastructure.adapter.out.persistence;

import com.l3vram.bank.account.infrastructure.adapter.out.persistence.entity.CustomerReferenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataCustomerReferenceRepository extends JpaRepository<CustomerReferenceEntity, Long> {
}
