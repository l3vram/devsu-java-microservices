package com.l3vram.bank.account.infrastructure.adapter.in.web.dto;

import com.l3vram.bank.account.domain.model.AccountType;
import com.l3vram.bank.account.domain.model.MovementType;

import java.math.BigDecimal;
import java.time.Instant;

public record StatementLineResponse(Instant fecha, String cliente, String numeroCuenta, AccountType tipoCuenta,
                                    BigDecimal saldoInicial, boolean estado, BigDecimal movimiento,
                                    BigDecimal saldoDisponible, MovementType tipoMovimiento, boolean reversado) {
}
