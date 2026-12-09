package com.l3vram.bank.account.infrastructure.adapter.in.web.dto;

import com.l3vram.bank.account.domain.model.MovementType;

import java.math.BigDecimal;
import java.time.Instant;

public record MovementResponse(Long id, Long cuentaId, Instant fecha, MovementType tipoMovimiento,
                               BigDecimal valor, BigDecimal saldo, boolean reversado, Long reversoDe) {
}

