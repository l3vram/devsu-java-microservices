package com.l3vram.bank.account.domain.port.in;

import com.l3vram.bank.account.domain.port.in.view.StatementReport;

import java.time.LocalDate;

public interface GenerateReportUseCase {

    /**
     * @param customerId cliente del reporte
     * @param from       fecha inicial, inclusive
     * @param to         fecha final, inclusive
     * @return estado de cuenta con movimientos y totales por cuenta
     */
    StatementReport generate(Long customerId, LocalDate from, LocalDate to);
}
