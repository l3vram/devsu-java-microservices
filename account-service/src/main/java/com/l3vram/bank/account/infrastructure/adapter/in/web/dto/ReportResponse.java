package com.l3vram.bank.account.infrastructure.adapter.in.web.dto;

import java.time.LocalDate;
import java.util.List;

public record ReportResponse(Long clienteId, String cliente, LocalDate fechaInicio, LocalDate fechaFin,
                             List<AccountStatementResponse> cuentas) {
}
