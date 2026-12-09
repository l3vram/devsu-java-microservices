package com.l3vram.bank.account.domain.model;

import com.l3vram.bank.account.domain.exception.DomainValidationException;
import com.l3vram.bank.account.domain.exception.InactiveAccountException;
import com.l3vram.bank.account.domain.exception.InsufficientBalanceException;

import java.math.BigDecimal;
import java.time.Instant;

public class Account {

    private final Long id;
    private final String number;
    private AccountType type;
    private final BigDecimal initialBalance;
    private BigDecimal balance;
    private boolean active;
    private final Long customerId;
    private final Long version;

    private Account(Long id, String number, AccountType type, BigDecimal initialBalance,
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

    /**
     * @param number         número de cuenta, solo digitos
     * @param initialBalance saldo inicial, no negativo
     * @return cuenta nueva activa con saldo disponible igual al inicial
     */
    public static Account open(String number, AccountType type, BigDecimal initialBalance, Long customerId) {
        if (number == null || !number.matches("\\d{6,20}")) {
            throw new DomainValidationException("El número de cuenta debe tener entre 6 y 20 dígitos");
        }
        if (type == null) {
            throw new DomainValidationException("El tipo de cuenta es obligatorio");
        }
        if (customerId == null) {
            throw new DomainValidationException("El cliente es obligatorio");
        }
        BigDecimal initial = Money.normalize(initialBalance, "saldo inicial");
        if (initial.signum() < 0) {
            throw new DomainValidationException("El saldo inicial no puede ser negativo");
        }
        return new Account(null, number, type, initial, initial, true, customerId, null);
    }

    /**
     * @param original movimiento a revertir, perteneciente a esta cuenta
     * @param date     instante del reverso
     * @return movimiento compensatorio con el valor opuesto al original
     */
    public Movement reverse(Movement original, Instant date) {
        if (!original.getAccountId().equals(id)) {
            throw new DomainValidationException("El movimiento no pertenece a la cuenta " + number);
        }
        // .negate() + -
        Movement reverse = register(original.getAmount().negate(), date, original.getId());
        original.markReversed();
        return reverse;
    }

    /**
     * @return cuenta reconstruida desde persistencia
     */
    public static Account restore(Long id, String number, AccountType type, BigDecimal initialBalance,
                                  BigDecimal balance, boolean active, Long customerId, Long version) {
        return new Account(id, number, type, initialBalance, balance, active, customerId, version);
    }

    /**
     * @param amount valor con signo: positivo deposita, negativo retira
     * @param date   instante del movimiento
     * @return movimiento registrado con el saldo resultante
     */
    public Movement applyMovement(BigDecimal amount, Instant date) {
        return register(amount, date, null);
    }


    private Movement register(BigDecimal amount, Instant date, Long reversalOf) {
        if (!active) {
            throw new InactiveAccountException(number);
        }
        BigDecimal value = Money.normalize(amount, "valor");
        if (value.signum() == 0) {
            throw new DomainValidationException("El valor del movimiento no puede ser 0");
        }
        BigDecimal newBalance = balance.add(value);
        if (newBalance.signum() < 0) {
            throw new InsufficientBalanceException();
        }
        this.balance = newBalance;
        return Movement.register(id, value, newBalance, date, reversalOf);
    }

    public void changeType(AccountType type) {
        if (type == null) {
            throw new DomainValidationException("El tipo de cuenta es obligatorio");
        }
        this.type = type;
    }

    public void activate() {
        this.active = true;
    }

    public void deactivate() {
        this.active = false;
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
