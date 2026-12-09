package com.l3vram.bank.customer.domain.port.in;

import com.l3vram.bank.customer.domain.model.Gender;

public record PatchCustomerCommand(
        String name, Gender gender, Integer age, String identification,
        String address, String phone, String password, Boolean active) {
}
