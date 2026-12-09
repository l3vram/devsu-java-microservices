package com.l3vram.bank.account.infrastructure.adapter.in.web.dto;

import com.l3vram.bank.account.domain.model.AccountType;
import jakarta.validation.constraints.NotNull;

public record UpdateAccountRequest(@NotNull AccountType tipoCuenta, @NotNull Boolean estado) {
}
