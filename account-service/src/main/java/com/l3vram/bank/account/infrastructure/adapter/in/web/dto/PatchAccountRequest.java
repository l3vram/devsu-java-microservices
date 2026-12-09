package com.l3vram.bank.account.infrastructure.adapter.in.web.dto;

import com.l3vram.bank.account.domain.model.AccountType;

public record PatchAccountRequest(AccountType tipoCuenta, Boolean estado) {
}

