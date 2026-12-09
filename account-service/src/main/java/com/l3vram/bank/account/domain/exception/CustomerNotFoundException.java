package com.l3vram.bank.account.domain.exception;

public class CustomerNotFoundException extends DomainException {

    public CustomerNotFoundException(Long customerId) {
        super("Cliente con id " + customerId + " no encontrado");
    }
}
