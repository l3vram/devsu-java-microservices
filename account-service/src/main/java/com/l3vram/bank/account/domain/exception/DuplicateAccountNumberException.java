package com.l3vram.bank.account.domain.exception;

public class DuplicateAccountNumberException extends DomainException {

    public DuplicateAccountNumberException(String accountNumber) {
        super("Ya existe una cuenta con el número " + accountNumber);
    }
}