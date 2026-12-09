package com.l3vram.bank.customer.domain.model.util;

import java.util.List;
import java.util.function.Function;

public record PageResult<T>(List<T> content, int page, int size, long totalElements, int totalPages) {

    /**
     * @param mapper conversion de cada elemento
     * @return página con el mismo metadato y el contenido convertido
     */
    public <R> PageResult<R> map(Function<T, R> mapper) {
        return new PageResult<>(content.stream().map(mapper).toList(), page, size, totalElements, totalPages);
    }
}
