package com.l3vram.bank.account.domain.model;

import java.math.BigDecimal;

public enum MovementType {
    DEPOSIT,
    WITHDRAWAL;

    /**
     * @param amount valor con signo, distinto de cero
     * @return DEPOSIT positivo, deposito, WITHDRAWAL negativo, retiro
     */
    public static MovementType from(BigDecimal amount) {
        return amount.signum() > 0 ? DEPOSIT : WITHDRAWAL;
    }
}
