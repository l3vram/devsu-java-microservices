package com.l3vram.bank.account.domain.port.in;

import com.l3vram.bank.account.domain.model.Movement;
import com.l3vram.bank.account.domain.model.util.PageQuery;
import com.l3vram.bank.account.domain.model.util.PageResult;

public interface GetMovementUseCase {
    /**
     * @param id identificador del movimiento
     * @return movimiento encontrado
     */
    Movement findById(Long id);

    /**
     * @param accountId cuenta a filtrar; null lista todos
     * @param pageQuery página solicitada
     * @return página de movimientos
     */
    PageResult<Movement> findAll(Long accountId, PageQuery pageQuery);
}
