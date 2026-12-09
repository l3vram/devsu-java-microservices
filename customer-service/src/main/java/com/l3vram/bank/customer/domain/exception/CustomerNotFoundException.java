package com.l3vram.bank.customer.domain.exception;

public class CustomerNotFoundException extends DomainException {
    public CustomerNotFoundException(Long id) {
        super("Cliente con id: " + id + " no encontrado");
    }
}
