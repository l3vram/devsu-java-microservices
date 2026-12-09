package com.l3vram.bank.account.domain.port.in.command;

import com.l3vram.bank.account.domain.model.AccountType;

import java.math.BigDecimal;

public record CreateAccountCommand(String number, AccountType type, BigDecimal initialBalance, Long customerId) {
}
