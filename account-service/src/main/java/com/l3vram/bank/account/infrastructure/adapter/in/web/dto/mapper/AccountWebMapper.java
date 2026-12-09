package com.l3vram.bank.account.infrastructure.adapter.in.web.dto.mapper;

import com.l3vram.bank.account.domain.model.Account;
import com.l3vram.bank.account.domain.model.Movement;
import com.l3vram.bank.account.domain.port.in.command.CreateAccountCommand;
import com.l3vram.bank.account.domain.port.in.command.UpdateAccountCommand;
import com.l3vram.bank.account.domain.port.in.view.AccountView;
import com.l3vram.bank.account.domain.port.in.view.ReversalResult;
import com.l3vram.bank.account.infrastructure.adapter.in.web.dto.*;

public final class AccountWebMapper {

    private AccountWebMapper() {
    }

    public static CreateAccountCommand toCommand(CreateAccountRequest r) {
        return new CreateAccountCommand(r.numeroCuenta(), r.tipoCuenta(), r.saldoInicial(), r.clienteId());
    }

    public static UpdateAccountCommand toCommand(UpdateAccountRequest r) {
        return new UpdateAccountCommand(r.tipoCuenta(), r.estado());
    }

    public static UpdateAccountCommand toCommand(PatchAccountRequest r) {
        return new UpdateAccountCommand(r.tipoCuenta(), r.estado());
    }

    public static AccountResponse toResponse(AccountView view) {
        Account a = view.account();
        return new AccountResponse(a.getId(), a.getNumber(), a.getType(), a.getInitialBalance(),
                a.getBalance(), a.isActive(), a.getCustomerId(), view.customerName());
    }

    public static MovementResponse toResponse(Movement m) {
        return new MovementResponse(m.getId(), m.getAccountId(), m.getDate(), m.getType(),
                m.getAmount(), m.getBalance(), m.isReversed(), m.getReversalOf());
    }

    public static ReversalResponse toResponse(ReversalResult r) {
        return new ReversalResponse(toResponse(r.original()), toResponse(r.reversal()));
    }
}
