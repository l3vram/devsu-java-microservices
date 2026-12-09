package com.l3vram.bank.account.domain.exception;

public class MovementNotFoundException extends DomainException {

    public MovementNotFoundException(Long movementId) {
        super("Movimiento con id " + movementId + " no encontrado");
    }
}
