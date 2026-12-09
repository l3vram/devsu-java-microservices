package com.l3vram.bank.account.application.service;

import com.l3vram.bank.account.domain.exception.AccountNotFoundException;
import com.l3vram.bank.account.domain.exception.MovementNotFoundException;
import com.l3vram.bank.account.domain.model.Account;
import com.l3vram.bank.account.domain.model.Movement;
import com.l3vram.bank.account.domain.model.util.PageQuery;
import com.l3vram.bank.account.domain.model.util.PageResult;
import com.l3vram.bank.account.domain.port.in.*;
import com.l3vram.bank.account.domain.port.in.view.ReversalResult;
import com.l3vram.bank.account.domain.port.out.AccountRepositoryPort;
import com.l3vram.bank.account.domain.port.out.MovementRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Clock;

@Service
@Transactional(readOnly = true)
public class MovementService implements RegisterMovementUseCase, GetMovementUseCase, ReverseMovementUseCase {

    private final AccountRepositoryPort accountRepository;
    private final MovementRepositoryPort movementRepository;
    private final Clock clock;

    public MovementService(AccountRepositoryPort accountRepository, MovementRepositoryPort movementRepository, Clock clock) {
        this.accountRepository = accountRepository;
        this.movementRepository = movementRepository;
        this.clock = clock;
    }

    @Override
    @Transactional
    public Movement register(String accountNumber, BigDecimal amount) {
        Account account = accountRepository.findByNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException(accountNumber));
        Movement movement = account.applyMovement(amount, clock.instant());
        accountRepository.save(account);
        return movementRepository.save(movement);
    }

    @Override
    @Transactional
    public ReversalResult reverse(Long movementId) {
        Movement original = findById(movementId);
        Account account = accountRepository.findById(original.getAccountId())
                .orElseThrow(() -> new AccountNotFoundException(String.valueOf(original.getAccountId())));
        Movement reversal = account.reverse(original, clock.instant());
        accountRepository.save(account);
        return new ReversalResult(movementRepository.save(original), movementRepository.save(reversal));
    }

    @Override
    public Movement findById(Long id) {
        return movementRepository.findById(id).orElseThrow(() -> new MovementNotFoundException(id));
    }

    @Override
    public PageResult<Movement> findAll(Long accountId, PageQuery pageQuery) {
        return accountId == null
                ? movementRepository.findAll(pageQuery)
                : movementRepository.findAllByAccountId(accountId, pageQuery);
    }
}
