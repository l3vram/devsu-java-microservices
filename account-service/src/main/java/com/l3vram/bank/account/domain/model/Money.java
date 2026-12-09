package com.l3vram.bank.account.domain.model;

import com.l3vram.bank.account.domain.exception.DomainValidationException;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Money {

    public static final int SCALE = 2;

    private Money() {
    }

    /**
     * @param value monto recibido
     * @param field nombre del campo para el mensaje de error
     * @return monto normalizado a 2 decimales
     */
    public static BigDecimal normalize(BigDecimal value, String field) {
        if (value == null) {
            throw new DomainValidationException("El campo " + field + " es obligatorio");
        }
        if (value.stripTrailingZeros().scale() > SCALE) {
            throw new DomainValidationException("El campo " + field + " admite máximo " + SCALE + " decimales");
        }
        return value.setScale(SCALE, RoundingMode.UNNECESSARY);
    }
}
