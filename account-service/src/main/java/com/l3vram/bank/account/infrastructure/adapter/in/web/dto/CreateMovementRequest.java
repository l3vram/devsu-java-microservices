package com.l3vram.bank.account.infrastructure.adapter.in.web.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CreateMovementRequest(
        @NotBlank String numeroCuenta,
        @NotNull @Digits(integer = 13, fraction = 2) BigDecimal valor) {
}

