package com.l3vram.bank.account.domain.model;

import com.l3vram.bank.account.domain.exception.DomainValidationException;

import java.math.BigDecimal;
import java.time.Instant;

public class Movement {

    private final Long id;
    private final Long accountId;
    private final Instant date;
    private final MovementType type;
    private final BigDecimal amount;
    private final BigDecimal balance;

    private boolean reversed;
    private final Long reversalOf;

    private Movement(Long id, Long accountId, Instant date, MovementType type, BigDecimal amount, BigDecimal balance, boolean reversed, Long reversalOf) {
        this.id = id;
        this.accountId = accountId;
        this.date = date;
        this.type = type;
        this.amount = amount;
        this.balance = balance;
        this.reversed = reversed;
        this.reversalOf = reversalOf;
    }

    static Movement register(Long accountId, BigDecimal amount, BigDecimal resultingBalance, Instant date, Long reversalOf) {
        return new Movement(null, accountId, date, MovementType.from(amount), amount,
                resultingBalance, false, reversalOf);
    }

    /**
     * @return movimiento reconstruido desde persistencia
     */
    public static Movement restore(Long id, Long accountId, Instant date, MovementType type, BigDecimal amount, BigDecimal balance, boolean reversed, Long reversalOf) {
        return new Movement(id, accountId, date, type, amount, balance, reversed, reversalOf);
    }

    void markReversed() {
        if (reversed) {
            throw new DomainValidationException("El movimiento " + id + " ya fue revertido");
        }
        if (reversalOf != null) {
            throw new DomainValidationException("No se puede revertir un reverso");
        }
        this.reversed = true;
    }

    public boolean isReversed() { return reversed; }
    public Long getReversalOf() { return reversalOf; }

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
}
