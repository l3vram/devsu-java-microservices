package com.l3vram.bank.account.infrastructure.adapter.out.persistence.mapper;

import com.l3vram.bank.account.domain.model.Account;
import com.l3vram.bank.account.domain.model.CustomerReference;
import com.l3vram.bank.account.domain.model.Movement;
import com.l3vram.bank.account.infrastructure.adapter.out.persistence.entity.AccountEntity;
import com.l3vram.bank.account.infrastructure.adapter.out.persistence.entity.CustomerReferenceEntity;
import com.l3vram.bank.account.infrastructure.adapter.out.persistence.entity.MovementEntity;

public final class AccountPersistenceMapper {

    private AccountPersistenceMapper() {
    }

    public static AccountEntity toEntity(Account a) {
        return new AccountEntity(a.getId(), a.getNumber(), a.getType(), a.getInitialBalance(),
                a.getBalance(), a.isActive(), a.getCustomerId(), a.getVersion());
    }

    public static Account toDomain(AccountEntity e) {
        return Account.restore(e.getId(), e.getNumber(), e.getType(), e.getInitialBalance(),
                e.getBalance(), e.isActive(), e.getCustomerId(), e.getVersion());
    }

    public static MovementEntity toEntity(Movement m) {
        return new MovementEntity(m.getId(), m.getAccountId(), m.getDate(), m.getType(),
                m.getAmount(), m.getBalance(), m.isReversed(), m.getReversalOf());
    }

    public static Movement toDomain(MovementEntity e) {
        return Movement.restore(e.getId(), e.getAccountId(), e.getDate(), e.getType(),
                e.getAmount(), e.getBalance(), e.isReversed(), e.getReversalOf());
    }

    public static CustomerReferenceEntity toEntity(CustomerReference c) {
        return new CustomerReferenceEntity(c.customerId(), c.name(), c.active(), c.updatedAt());
    }

    public static CustomerReference toDomain(CustomerReferenceEntity e) {
        return new CustomerReference(e.getCustomerId(), e.getName(), e.isActive(), e.getUpdatedAt());
    }
}
