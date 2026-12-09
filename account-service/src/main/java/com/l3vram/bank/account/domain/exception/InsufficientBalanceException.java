package com.l3vram.bank.account.domain.exception;

public class InsufficientBalanceException extends DomainException {

    public InsufficientBalanceException() {
        super("Saldo no disponible");
    }
}
