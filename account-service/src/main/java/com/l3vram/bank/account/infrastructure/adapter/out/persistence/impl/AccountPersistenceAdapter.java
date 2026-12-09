package com.l3vram.bank.account.infrastructure.adapter.out.persistence.impl;

import com.l3vram.bank.account.domain.model.Account;
import com.l3vram.bank.account.domain.model.util.PageQuery;
import com.l3vram.bank.account.domain.model.util.PageResult;
import com.l3vram.bank.account.domain.port.out.AccountRepositoryPort;
import com.l3vram.bank.account.infrastructure.adapter.out.persistence.entity.AccountEntity;
import com.l3vram.bank.account.infrastructure.adapter.out.persistence.SpringDataAccountRepository;
import com.l3vram.bank.account.infrastructure.adapter.out.persistence.mapper.AccountPersistenceMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class AccountPersistenceAdapter implements AccountRepositoryPort {

    private final SpringDataAccountRepository repository;

    public AccountPersistenceAdapter(SpringDataAccountRepository repository) {
        this.repository = repository;
    }

    @Override
    public Account save(Account account) {
        return AccountPersistenceMapper.toDomain(repository.save(AccountPersistenceMapper.toEntity(account)));
    }

    @Override
    public Optional<Account> findById(Long id) {
        return repository.findById(id).map(AccountPersistenceMapper::toDomain);
    }

    @Override
    public Optional<Account> findByNumber(String number) {
        return repository.findByNumber(number).map(AccountPersistenceMapper::toDomain);
    }

    @Override
    public boolean existsByNumber(String number) {
        return repository.existsByNumber(number);
    }

    @Override
    public PageResult<Account> findAll(PageQuery pageQuery) {
        Page<AccountEntity> page = repository.findAll(
                PageRequest.of(pageQuery.page(), pageQuery.size(), Sort.by("id")));
        return new PageResult<>(page.getContent().stream().map(AccountPersistenceMapper::toDomain).toList(),
                page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }

    @Override
    public List<Account> findAllByCustomerId(Long customerId) {
        return repository.findAllByCustomerIdOrderByIdAsc(customerId).stream()
                .map(AccountPersistenceMapper::toDomain).toList();
    }
}
