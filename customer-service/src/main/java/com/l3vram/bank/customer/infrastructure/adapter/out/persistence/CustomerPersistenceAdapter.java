package com.l3vram.bank.customer.infrastructure.adapter.out.persistence;

import com.l3vram.bank.customer.domain.model.Customer;
import com.l3vram.bank.customer.domain.model.util.PageQuery;
import com.l3vram.bank.customer.domain.model.util.PageResult;
import com.l3vram.bank.customer.domain.port.out.CustomerRepositoryPort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class CustomerPersistenceAdapter implements CustomerRepositoryPort {

    private final SpringDataCustomerRepository repository;

    public CustomerPersistenceAdapter(SpringDataCustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public Customer save(Customer customer) {
        CustomerEntity saved = repository.save(CustomerPersistenceMapper.toEntity(customer));
        return CustomerPersistenceMapper.toDomain(saved);
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return repository.findById(id).map(CustomerPersistenceMapper::toDomain);
    }

    @Override
    public PageResult<Customer> findAll(PageQuery pageQuery) {
        Page<CustomerEntity> page = repository.findAll(PageRequest.of(pageQuery.page(), pageQuery.size(), Sort.by("id")));
        return new PageResult<>(page.getContent().stream().map(CustomerPersistenceMapper::toDomain).toList(),
                page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }

    @Override
    public boolean existsByIdentification(String identification) {
        return repository.existsByIdentification(identification);
    }

    @Override
    public boolean existsByIdentificationAndIdNot(String identification, Long id) {
        return repository.existsByIdentificationAndIdNot(identification, id);
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
