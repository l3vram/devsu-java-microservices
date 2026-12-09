package com.l3vram.bank.account.domain.port.in;

import com.l3vram.bank.account.domain.port.in.view.ReversalResult;

public interface ReverseMovementUseCase {
    /**
     * @param movementId movimiento a revertir
     * @return original marcado y movimiento compensatorio
     */
    ReversalResult reverse(Long movementId);
}
