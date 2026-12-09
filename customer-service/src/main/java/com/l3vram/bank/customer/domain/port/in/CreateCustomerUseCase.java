package com.l3vram.bank.customer.domain.port.in;

import com.l3vram.bank.customer.domain.model.Customer;

public interface CreateCustomerUseCase {
    Customer create(CreateCustomerCommand command);
}
