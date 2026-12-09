package com.l3vram.bank.account.domain.exception;

public class InactiveAccountException extends DomainException {

    public InactiveAccountException(String accountNumber) {
        super("La cuenta " + accountNumber + " está inactiva");
    }
}
