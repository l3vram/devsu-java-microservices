package com.l3vram.bank.account.application.service;

import com.l3vram.bank.account.domain.model.CustomerReference;
import com.l3vram.bank.account.domain.port.in.SyncCustomerUseCase;
import com.l3vram.bank.account.domain.port.out.CustomerReferenceRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerSyncService implements SyncCustomerUseCase {

    private final CustomerReferenceRepositoryPort repository;

    public CustomerSyncService(CustomerReferenceRepositoryPort repository) {
        this.repository = repository;
    }

    //*
    // si no esta se guarda,
    // si exite revisa que sea nuevo
    // si esta repetido se descarta
    // */

    @Override
    @Transactional
    public void sync(CustomerReference customer) {
        boolean isNewer = repository.findById(customer.customerId())
                .map(current -> current.isOlderThan(customer.updatedAt()))
                .orElse(true);
        if (isNewer) {
            repository.save(customer);
        }
    }
}
