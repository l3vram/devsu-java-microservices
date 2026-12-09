package com.l3vram.bank.account.domain.port.in;

import com.l3vram.bank.account.domain.model.util.PageQuery;
import com.l3vram.bank.account.domain.model.util.PageResult;
import com.l3vram.bank.account.domain.port.in.view.AccountView;

public interface GetAccountUseCase {
    /**
     * @param id identificador de la cuenta
     * @return cuenta con el nombre del cliente
     */
    AccountView findById(Long id);

    /**
     * @param pageQuery página solicitada
     * @return página de cuentas
     */
    PageResult<AccountView> findAll(PageQuery pageQuery);
}
