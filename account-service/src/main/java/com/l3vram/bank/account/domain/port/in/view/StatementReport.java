package com.l3vram.bank.account.domain.port.in.view;

import java.time.LocalDate;
import java.util.List;

public record StatementReport(Long customerId, String customerName, LocalDate from, LocalDate to,
                              List<AccountStatement> accounts) {
}
