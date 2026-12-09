package com.l3vram.bank.account.infrastructure.adapter.out.persistence;

import com.l3vram.bank.account.infrastructure.adapter.out.persistence.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataAccountRepository extends JpaRepository<AccountEntity, Long> {

    Optional<AccountEntity> findByNumber(String number);

    boolean existsByNumber(String number);

    List<AccountEntity> findAllByCustomerIdOrderByIdAsc(Long customerId);
}
