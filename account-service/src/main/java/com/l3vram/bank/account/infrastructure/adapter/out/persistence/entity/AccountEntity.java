package com.l3vram.bank.account.infrastructure.adapter.out.persistence.entity;

import com.l3vram.bank.account.domain.model.AccountType;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "account")
public class AccountEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String number;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private AccountType type;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal initialBalance;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal balance;

    @Column(nullable = false)
    private boolean active;

    @Column(nullable = false)
    private Long customerId;

    @Version
    private Long version;

    protected AccountEntity() {
    }

    public AccountEntity(Long id, String number, AccountType type, BigDecimal initialBalance,
                         BigDecimal balance, boolean active, Long customerId, Long version) {
        this.id = id;
        this.number = number;
        this.type = type;
        this.initialBalance = initialBalance;
        this.balance = balance;
        this.active = active;
        this.customerId = customerId;
        this.version = version;
    }

    public Long getId() {
        return id;
    }

    public String getNumber() {
        return number;
    }

    public AccountType getType() {
        return type;
    }

    public BigDecimal getInitialBalance() {
        return initialBalance;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public boolean isActive() {
        return active;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public Long getVersion() {
        return version;
    }
}
