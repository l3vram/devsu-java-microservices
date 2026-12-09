package com.l3vram.bank.account.domain.port.in.command;

import com.l3vram.bank.account.domain.model.AccountType;

public record UpdateAccountCommand(AccountType type, Boolean active) {
}
