package com.l3vram.bank.customer.infrastructure.adapter.in.web.dto;

import com.l3vram.bank.customer.domain.model.Gender;

public record CustomerResponse(
        Long clienteId, String nombre, Gender genero, Integer edad,
        String identificacion, String direccion, String telefono, boolean estado) {
}
