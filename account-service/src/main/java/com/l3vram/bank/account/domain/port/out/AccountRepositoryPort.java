package com.l3vram.bank.account.domain.port.out;

import com.l3vram.bank.account.domain.model.Account;
import com.l3vram.bank.account.domain.model.util.PageQuery;
import com.l3vram.bank.account.domain.model.util.PageResult;

import java.util.List;
import java.util.Optional;

public interface AccountRepositoryPort {

    Account save(Account account);

    Optional<Account> findById(Long id);

    Optional<Account> findByNumber(String number);

    boolean existsByNumber(String number);

    PageResult<Account> findAll(PageQuery pageQuery);

    List<Account> findAllByCustomerId(Long customerId);
}
