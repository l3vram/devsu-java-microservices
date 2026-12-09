package com.l3vram.bank.account.infrastructure.adapter.in.web.dto;

import com.l3vram.bank.account.domain.model.AccountType;

import java.math.BigDecimal;
import java.util.List;

public record AccountStatementResponse(String numeroCuenta, AccountType tipoCuenta, boolean estado,
                                       BigDecimal saldoActual, BigDecimal totalDepositos, BigDecimal totalRetiros,
                                       List<StatementLineResponse> movimientos) {
}
