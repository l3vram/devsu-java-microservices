package com.l3vram.bank.account.domain.exception;

public class InactiveCustomerException extends DomainException {

    public InactiveCustomerException(Long customerId) {
        super("El cliente " + customerId + " está inactivo");
    }
}
