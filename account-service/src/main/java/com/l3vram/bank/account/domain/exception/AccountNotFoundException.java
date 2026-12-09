package com.l3vram.bank.account.domain.exception;

public class AccountNotFoundException extends DomainException {

    public AccountNotFoundException(String accountNumber) {
        super("Cuenta " + accountNumber + " no encontrada");
    }
}
