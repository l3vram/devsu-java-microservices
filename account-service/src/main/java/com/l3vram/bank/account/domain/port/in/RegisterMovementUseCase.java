package com.l3vram.bank.account.domain.port.in;

import com.l3vram.bank.account.domain.model.Movement;

import java.math.BigDecimal;

public interface RegisterMovementUseCase {
    /**
     * @param accountNumber número de la cuenta
     * @param amount        valor con signo: positivo deposita, negativo retira
     * @return movimiento registrado con el saldo resultante
     */
    Movement register(String accountNumber, BigDecimal amount);
}
