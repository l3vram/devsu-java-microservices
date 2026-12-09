package com.l3vram.bank.account.application.service;

import com.l3vram.bank.account.domain.exception.CustomerNotFoundException;
import com.l3vram.bank.account.domain.exception.DomainValidationException;
import com.l3vram.bank.account.domain.model.Account;
import com.l3vram.bank.account.domain.model.CustomerReference;
import com.l3vram.bank.account.domain.model.Movement;
import com.l3vram.bank.account.domain.port.in.GenerateReportUseCase;
import com.l3vram.bank.account.domain.port.in.view.AccountStatement;
import com.l3vram.bank.account.domain.port.in.view.StatementReport;
import com.l3vram.bank.account.domain.port.out.AccountRepositoryPort;
import com.l3vram.bank.account.domain.port.out.CustomerReferenceRepositoryPort;
import com.l3vram.bank.account.domain.port.out.MovementRepositoryPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ReportService implements GenerateReportUseCase {

    private static final int MAX_RANGE_DAYS = 366;

    private final CustomerReferenceRepositoryPort customerRepository;
    private final AccountRepositoryPort accountRepository;
    private final MovementRepositoryPort movementRepository;
    private final ZoneId zone;

    public ReportService(CustomerReferenceRepositoryPort customerRepository, AccountRepositoryPort accountRepository,
                         MovementRepositoryPort movementRepository, @Value("${app.report.zone}") String zone) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
        this.movementRepository = movementRepository;
        this.zone = ZoneId.of(zone);
    }

    @Override
    public StatementReport generate(Long customerId, LocalDate from, LocalDate to) {
        if (from.isAfter(to)) {
            throw new DomainValidationException("La fecha inicial no puede ser posterior a la final");
        }
        if (from.plusDays(MAX_RANGE_DAYS).isBefore(to)) {
            throw new DomainValidationException("El rango no puede superar " + MAX_RANGE_DAYS + " días");
        }
        CustomerReference customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException(customerId));
        List<Account> accounts = accountRepository.findAllByCustomerId(customerId);
        Instant start = from.atStartOfDay(zone).toInstant();
        Instant end = to.plusDays(1).atStartOfDay(zone).toInstant();
        Map<Long, List<Movement>> byAccount = movementRepository
                .findAllByAccountIdsAndDateRange(accounts.stream().map(Account::getId).toList(), start, end)
                .stream().collect(Collectors.groupingBy(Movement::getAccountId));
        List<AccountStatement> statements = accounts.stream()
                .map(account -> statement(account, byAccount.getOrDefault(account.getId(), List.of())))
                .toList();
        return new StatementReport(customer.customerId(), customer.name(), from, to, statements);
    }

    private static AccountStatement statement(Account account, List<Movement> movements) {
        return new AccountStatement(account, sum(movements, 1), sum(movements, -1), movements);
    }

    private static BigDecimal sum(List<Movement> movements, int signum) {
        return movements.stream().map(Movement::getAmount)
                .filter(amount -> amount.signum() == signum)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
