package com.l3vram.bank.account.application.service;

import com.l3vram.bank.account.domain.exception.*;
import com.l3vram.bank.account.domain.model.Account;
import com.l3vram.bank.account.domain.model.CustomerReference;
import com.l3vram.bank.account.domain.model.util.PageQuery;
import com.l3vram.bank.account.domain.model.util.PageResult;
import com.l3vram.bank.account.domain.port.in.*;
import com.l3vram.bank.account.domain.port.in.command.CreateAccountCommand;
import com.l3vram.bank.account.domain.port.in.command.UpdateAccountCommand;
import com.l3vram.bank.account.domain.port.in.view.AccountView;
import com.l3vram.bank.account.domain.port.out.AccountRepositoryPort;
import com.l3vram.bank.account.domain.port.out.CustomerReferenceRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class AccountService implements CreateAccountUseCase, GetAccountUseCase, UpdateAccountUseCase {

    private final AccountRepositoryPort accountRepository;
    private final CustomerReferenceRepositoryPort customerRepository;

    public AccountService(AccountRepositoryPort accountRepository, CustomerReferenceRepositoryPort customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    @Transactional
    @jakarta.transaction.Transactional(rollbackOn =  Exception.class)
    public AccountView create(CreateAccountCommand command) {
        if (accountRepository.existsByNumber(command.number())) {
            throw new DuplicateAccountNumberException(command.number());
        }
        CustomerReference customer = customerRepository.findById(command.customerId())
                .orElseThrow(() -> new CustomerNotFoundException(command.customerId()));
        if (!customer.active()) {
            throw new InactiveCustomerException(customer.customerId());
        }
        Account account = Account.open(command.number(), command.type(), command.initialBalance(), command.customerId());
        return new AccountView(accountRepository.save(account), customer.name());
    }

    @Override
    public AccountView findById(Long id) {
        return toView(load(id));
    }

    @Override
    public PageResult<AccountView> findAll(PageQuery pageQuery) {
        PageResult<Account> page = accountRepository.findAll(pageQuery);
        Map<Long, String> names = customerRepository.findAllByIds(
                        page.content().stream().map(Account::getCustomerId).distinct().toList())
                .stream().collect(Collectors.toMap(CustomerReference::customerId, CustomerReference::name));
        return page.map(account -> new AccountView(account, names.get(account.getCustomerId())));
    }

    @Override
    @Transactional
    public AccountView update(Long id, UpdateAccountCommand command) {
        Account account = load(id);
        if (command.type() != null) {
            account.changeType(command.type());
        }
        if (command.active() != null) {
            if (command.active()) {
                account.activate();
            } else {
                account.deactivate();
            }
        }
        return toView(accountRepository.save(account));
    }

    private Account load(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(String.valueOf(id)));
    }

    private AccountView toView(Account account) {
        String name = customerRepository.findById(account.getCustomerId())
                .map(CustomerReference::name).orElse(null);
        return new AccountView(account, name);
    }
}
