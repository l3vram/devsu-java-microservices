package com.l3vram.bank.account.domain.port.in;

import com.l3vram.bank.account.domain.port.in.command.CreateAccountCommand;
import com.l3vram.bank.account.domain.port.in.view.AccountView;

public interface CreateAccountUseCase {
    /**
     * @param command datos de la cuenta a abrir
     * @return cuenta creada con el nombre del cliente
     */
    AccountView create(CreateAccountCommand command);
}
