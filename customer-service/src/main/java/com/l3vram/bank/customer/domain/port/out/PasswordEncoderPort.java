package com.l3vram.bank.customer.domain.port.out;

public interface PasswordEncoderPort {

    /**
     * @param rawPassword contraseña en texto plano
     * @return contraseña cifrada
     */
    String encode(String rawPassword);
}
