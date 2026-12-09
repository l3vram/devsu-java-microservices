package com.l3vram.bank.account.infrastructure.adapter.out.persistence.entity;

import com.l3vram.bank.account.domain.model.MovementType;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "movement")
public class MovementEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long accountId;

    @Column(name = "movement_date", nullable = false)
    private Instant date;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private MovementType type;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal balance;

    @Column(nullable = false)
    private boolean reversed;

    @Column(unique = true)
    private Long reversalOf;

    protected MovementEntity() {
    }

    public MovementEntity(Long id, Long accountId, Instant date, MovementType type, BigDecimal amount,
                          BigDecimal balance, boolean reversed, Long reversalOf) {
        this.id = id;
        this.accountId = accountId;
        this.date = date;
        this.type = type;
        this.amount = amount;
        this.balance = balance;
        this.reversed = reversed;
        this.reversalOf = reversalOf;
    }

    public Long getId() {
        return id;
    }

    public Long getAccountId() {
        return accountId;
    }

    public Instant getDate() {
        return date;
    }

    public MovementType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public boolean isReversed() {
        return reversed;
    }

    public Long getReversalOf() {
        return reversalOf;
    }
}
