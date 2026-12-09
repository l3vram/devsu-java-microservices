package com.l3vram.bank.account.domain.port.in;

import com.l3vram.bank.account.domain.port.in.command.UpdateAccountCommand;
import com.l3vram.bank.account.domain.port.in.view.AccountView;

public interface UpdateAccountUseCase {
    /**
     * @param id      identificador de la cuenta
     * @param command campos a cambiar; null conserva el valor actual
     * @return cuenta actualizada
     */
    AccountView update(Long id, UpdateAccountCommand command);
}
