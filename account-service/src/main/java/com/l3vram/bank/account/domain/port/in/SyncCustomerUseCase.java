package com.l3vram.bank.account.domain.port.in;

import com.l3vram.bank.account.domain.model.CustomerReference;

public interface SyncCustomerUseCase {

    /**
     * @param customer estado del cliente recibido en el evento
     */
    void sync(CustomerReference customer);
}
