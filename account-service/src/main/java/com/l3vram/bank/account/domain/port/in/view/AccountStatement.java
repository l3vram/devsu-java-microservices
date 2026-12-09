package com.l3vram.bank.account.domain.port.in.view;

import com.l3vram.bank.account.domain.model.Account;
import com.l3vram.bank.account.domain.model.Movement;

import java.math.BigDecimal;
import java.util.List;

public record AccountStatement(Account account, BigDecimal totalDeposits, BigDecimal totalWithdrawals,
                               List<Movement> movements) {
}
