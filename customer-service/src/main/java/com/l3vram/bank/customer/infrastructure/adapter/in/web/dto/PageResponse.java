package com.l3vram.bank.customer.infrastructure.adapter.in.web.dto;

import com.l3vram.bank.customer.domain.model.util.PageResult;

import java.util.List;

public record PageResponse<T>(List<T> contenido, int pagina, int tamano, long totalElementos, int totalPaginas) {
    /**
     * @param result página del dominio
     * @return página con el formato del contrato HTTP
     */
    public static <T> PageResponse<T> from(PageResult<T> result) {
        return new PageResponse<>(result.content(), result.page(), result.size(),
                result.totalElements(), result.totalPages());
    }
}
