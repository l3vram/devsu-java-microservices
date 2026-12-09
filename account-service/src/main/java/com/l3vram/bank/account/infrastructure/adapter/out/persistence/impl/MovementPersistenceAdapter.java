package com.l3vram.bank.account.infrastructure.adapter.out.persistence.impl;

import com.l3vram.bank.account.domain.model.Movement;
import com.l3vram.bank.account.domain.model.util.PageQuery;
import com.l3vram.bank.account.domain.model.util.PageResult;
import com.l3vram.bank.account.domain.port.out.MovementRepositoryPort;
import com.l3vram.bank.account.infrastructure.adapter.out.persistence.entity.MovementEntity;
import com.l3vram.bank.account.infrastructure.adapter.out.persistence.SpringDataMovementRepository;
import com.l3vram.bank.account.infrastructure.adapter.out.persistence.mapper.AccountPersistenceMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Component
public class MovementPersistenceAdapter implements MovementRepositoryPort {

    private final SpringDataMovementRepository repository;

    public MovementPersistenceAdapter(SpringDataMovementRepository repository) {
        this.repository = repository;
    }

    @Override
    public Movement save(Movement movement) {
        return AccountPersistenceMapper.toDomain(repository.save(AccountPersistenceMapper.toEntity(movement)));
    }

    @Override
    public Optional<Movement> findById(Long id) {
        return repository.findById(id).map(AccountPersistenceMapper::toDomain);
    }

    @Override
    public PageResult<Movement> findAll(PageQuery pageQuery) {
        return toPageResult(repository.findAll(pageRequest(pageQuery)));
    }

    @Override
    public PageResult<Movement> findAllByAccountId(Long accountId, PageQuery pageQuery) {
        return toPageResult(repository.findAllByAccountId(accountId, pageRequest(pageQuery)));
    }

    @Override
    public List<Movement> findAllByAccountIdsAndDateRange(Collection<Long> accountIds, Instant from, Instant to) {
        if (accountIds.isEmpty()) {
            return List.of();
        }
        return repository.findForReport(accountIds, from, to).stream()
                .map(AccountPersistenceMapper::toDomain).toList();
    }

    private static PageRequest pageRequest(PageQuery pageQuery) {
        return PageRequest.of(pageQuery.page(), pageQuery.size(), Sort.by("date", "id"));
    }

    private static PageResult<Movement> toPageResult(Page<MovementEntity> page) {
        return new PageResult<>(page.getContent().stream().map(AccountPersistenceMapper::toDomain).toList(),
                page.getNumber(), page.getSize(), page.getTotalElements(), page.getTotalPages());
    }
}
