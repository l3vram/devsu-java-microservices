package com.l3vram.bank.customer.domain.model.util;

import com.l3vram.bank.customer.domain.exception.DomainValidationException;

public record PageQuery(int page, int size) {

    public static final int MAX_SIZE = 100;

    public PageQuery {
        if (page < 0) {
            throw new DomainValidationException("La página no puede ser negativa");
        }
        if (size < 1 || size > MAX_SIZE) {
            throw new DomainValidationException("El tamaño de página debe estar entre 1 y " + MAX_SIZE);
        }
    }
}
