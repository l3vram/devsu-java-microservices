package com.l3vram.bank.customer.domain.port.in;

import com.l3vram.bank.customer.domain.model.Customer;

public interface UpdateCustomerUseCase {

    Customer update(Long id, UpdateCustomerCommand command);

    Customer patch(Long id, PatchCustomerCommand command);
}
