package com.l3vram.bank.customer.domain.exception;

public class DuplicateIdentificationException extends DomainException {

    public DuplicateIdentificationException(String identification) {
        super("Ya existe una persona con la identificacion: " + identification);
    }
}
