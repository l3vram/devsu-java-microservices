package com.l3vram.bank.account.infrastructure.adapter.out.persistence.impl;

import com.l3vram.bank.account.domain.model.CustomerReference;
import com.l3vram.bank.account.domain.port.out.CustomerReferenceRepositoryPort;
import com.l3vram.bank.account.infrastructure.adapter.out.persistence.SpringDataCustomerReferenceRepository;
import com.l3vram.bank.account.infrastructure.adapter.out.persistence.mapper.AccountPersistenceMapper;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Component
public class CustomerReferencePersistenceAdapter implements CustomerReferenceRepositoryPort {

    private final SpringDataCustomerReferenceRepository repository;

    public CustomerReferencePersistenceAdapter(SpringDataCustomerReferenceRepository repository) {
        this.repository = repository;
    }

    @Override
    public Optional<CustomerReference> findById(Long customerId) {
        return repository.findById(customerId).map(AccountPersistenceMapper::toDomain);
    }

    @Override
    public void save(CustomerReference customer) {
        repository.save(AccountPersistenceMapper.toEntity(customer));
    }

    @Override
    public List<CustomerReference> findAllByIds(Collection<Long> customerIds) {
        return repository.findAllById(customerIds).stream().map(AccountPersistenceMapper::toDomain).toList();
    }
}
