package com.l3vram.bank.account.domain.port.in.view;

import com.l3vram.bank.account.domain.model.Account;

public record AccountView(Account account, String customerName) {
}
