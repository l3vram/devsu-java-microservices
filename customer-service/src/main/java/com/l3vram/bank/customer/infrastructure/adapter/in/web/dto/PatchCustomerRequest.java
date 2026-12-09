package com.l3vram.bank.customer.infrastructure.adapter.in.web.dto;

import com.l3vram.bank.customer.domain.model.Gender;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record PatchCustomerRequest(
        @Size(min = 1, max = 100) String nombre,
        Gender genero,
        @Positive Integer edad,
        @Size(min = 1, max = 20) String identificacion,
        @Size(max = 200) String direccion,
        @Pattern(regexp = "^\\d{7,15}$", message = "debe contener entre 7 y 15 dígitos") String telefono,
        @Size(min = 4, max = 64) String contrasena,
        Boolean estado) {
}
