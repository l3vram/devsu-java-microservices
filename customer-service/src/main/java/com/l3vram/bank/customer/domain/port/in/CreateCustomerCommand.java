package com.l3vram.bank.customer.domain.port.in;

import com.l3vram.bank.customer.domain.model.Gender;

public record CreateCustomerCommand(
        String name, Gender gender, Integer age, String identification,
        String address, String phone, String password) {
}
