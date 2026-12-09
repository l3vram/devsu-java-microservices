package com.l3vram.bank.account.domain.model;

import com.l3vram.bank.account.domain.exception.DomainValidationException;
import com.l3vram.bank.account.domain.exception.InactiveAccountException;
import com.l3vram.bank.account.domain.exception.InsufficientBalanceException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class AccountTest {

    private static final Instant NOW = Instant.parse("2026-02-10T15:00:00Z");

    private Account account(String balance) {
        return Account.restore(1L, "478758", AccountType.SAVINGS, new BigDecimal("2000"),
                new BigDecimal(balance), true, 4L, 0L);
    }

    @Test
    void withdrawalUpdatesBalanceAndRecordsMovement() {
        Account account = account("2000.00");

        Movement movement = account.applyMovement(new BigDecimal("-575"), NOW);

        assertThat(account.getBalance()).isEqualByComparingTo("1425");
        assertThat(movement.getType()).isEqualTo(MovementType.WITHDRAWAL);
        assertThat(movement.getBalance()).isEqualByComparingTo("1425");
        assertThat(movement.getAccountId()).isEqualTo(1L);
    }

    @Test
    void depositIsDerivedFromPositiveAmount() {
        Movement movement = account("100.00").applyMovement(new BigDecimal("600"), NOW);

        assertThat(movement.getType()).isEqualTo(MovementType.DEPOSIT);
        assertThat(movement.getBalance()).isEqualByComparingTo("700");
    }

    @Test
    void withdrawalAboveBalanceFailsWithSaldoNoDisponibleAndKeepsBalance() {
        Account account = account("100.00");

        assertThatThrownBy(() -> account.applyMovement(new BigDecimal("-100.01"), NOW))
                .isInstanceOf(InsufficientBalanceException.class)
                .hasMessage("Saldo no disponible");
        assertThat(account.getBalance()).isEqualByComparingTo("100");
    }

    @Test
    void withdrawingExactBalanceLeavesZero() {
        Account account = account("100.00");

        account.applyMovement(new BigDecimal("-100"), NOW);

        assertThat(account.getBalance()).isEqualByComparingTo("0");
    }

    @Test
    void rejectsZeroAndMoreThanTwoDecimals() {
        assertThatThrownBy(() -> account("100").applyMovement(BigDecimal.ZERO, NOW))
                .isInstanceOf(DomainValidationException.class);
        assertThatThrownBy(() -> account("100").applyMovement(new BigDecimal("1.005"), NOW))
                .isInstanceOf(DomainValidationException.class);
    }

    @Test
    void inactiveAccountRejectsMovements() {
        Account account = account("100");
        account.deactivate();

        assertThatThrownBy(() -> account.applyMovement(BigDecimal.TEN, NOW))
                .isInstanceOf(InactiveAccountException.class);
    }

    @Test
    void reverseCreatesCompensatingMovementAndMarksOriginal() {
        Account account = account("1425.00");
        Movement original = Movement.restore(10L, 1L, NOW, MovementType.WITHDRAWAL,
                new BigDecimal("-575.00"), new BigDecimal("1425.00"), false, null);

        Movement reversal = account.reverse(original, NOW.plusSeconds(60));

        assertThat(reversal.getAmount()).isEqualByComparingTo("575");
        assertThat(reversal.getReversalOf()).isEqualTo(10L);
        assertThat(original.isReversed()).isTrue();
        assertThat(account.getBalance()).isEqualByComparingTo("2000");
        assertThatThrownBy(() -> account.reverse(original, NOW)).isInstanceOf(DomainValidationException.class);
    }

    @Test
    void reversingDepositWithoutFundsFailsAndLeavesOriginalUntouched() {
        Account account = account("50.00");
        Movement deposit = Movement.restore(11L, 1L, NOW, MovementType.DEPOSIT,
                new BigDecimal("600.00"), new BigDecimal("650.00"), false, null);

        assertThatThrownBy(() -> account.reverse(deposit, NOW)).isInstanceOf(InsufficientBalanceException.class);
        assertThat(deposit.isReversed()).isFalse();
    }

    @Test
    void openValidatesNumberAndInitialBalance() {
        assertThatThrownBy(() -> Account.open("12A", AccountType.SAVINGS, BigDecimal.TEN, 4L))
                .isInstanceOf(DomainValidationException.class);
        assertThatThrownBy(() -> Account.open("478758", AccountType.SAVINGS, new BigDecimal("-1"), 4L))
                .isInstanceOf(DomainValidationException.class);
        Account opened = Account.open("478758", AccountType.CHECKING, new BigDecimal("100"), 4L);
        assertThat(opened.isActive()).isTrue();
        assertThat(opened.getBalance()).isEqualByComparingTo(opened.getInitialBalance());
    }
}
