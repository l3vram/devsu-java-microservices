package com.l3vram.bank.account.infrastructure.adapter.in.web.dto.mapper;

import com.l3vram.bank.account.domain.model.Account;
import com.l3vram.bank.account.domain.model.Movement;
import com.l3vram.bank.account.domain.port.in.view.AccountStatement;
import com.l3vram.bank.account.domain.port.in.view.StatementReport;
import com.l3vram.bank.account.infrastructure.adapter.in.web.dto.AccountStatementResponse;
import com.l3vram.bank.account.infrastructure.adapter.in.web.dto.ReportResponse;
import com.l3vram.bank.account.infrastructure.adapter.in.web.dto.StatementLineResponse;

public final class ReportWebMapper {

    private ReportWebMapper() {
    }

    public static ReportResponse toResponse(StatementReport report) {
        return new ReportResponse(report.customerId(), report.customerName(), report.from(), report.to(),
                report.accounts().stream().map(s -> toResponse(s, report.customerName())).toList());
    }

    private static AccountStatementResponse toResponse(AccountStatement s, String customerName) {
        Account a = s.account();
        return new AccountStatementResponse(a.getNumber(), a.getType(), a.isActive(), a.getBalance(),
                s.totalDeposits(), s.totalWithdrawals(),
                s.movements().stream().map(m -> toLine(m, a, customerName)).toList());
    }

    private static StatementLineResponse toLine(Movement m, Account a, String customerName) {
        return new StatementLineResponse(m.getDate(), customerName, a.getNumber(), a.getType(),
                m.getBalance().subtract(m.getAmount()), a.isActive(), m.getAmount(), m.getBalance(),
                m.getType(), m.isReversed());
    }
}
