package com.l3vram.bank.account.infrastructure.adapter.in.web.dto;

import com.l3vram.bank.account.domain.model.AccountType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CreateAccountRequest(
        @NotBlank @Pattern(regexp = "^\\d{6,20}$", message = "debe contener entre 6 y 20 dígitos") String numeroCuenta,
        @NotNull AccountType tipoCuenta,
        @NotNull @PositiveOrZero @Digits(integer = 13, fraction = 2) BigDecimal saldoInicial,
        @NotNull @Positive Long clienteId) {
}

