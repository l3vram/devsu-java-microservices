package com.l3vram.bank.account.infrastructure.adapter.in.web.dto;

import com.l3vram.bank.account.domain.model.AccountType;

import java.math.BigDecimal;

public record AccountResponse(Long id, String numeroCuenta, AccountType tipoCuenta, BigDecimal saldoInicial,
                              BigDecimal saldoDisponible, boolean estado, Long clienteId, String cliente) {
}

