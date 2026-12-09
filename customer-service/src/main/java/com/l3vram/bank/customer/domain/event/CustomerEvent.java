package com.l3vram.bank.customer.domain.event;

import com.l3vram.bank.customer.domain.model.Customer;

import java.time.Instant;
import java.util.UUID;

public record CustomerEvent(UUID eventId, CustomerEventType type, Long customerId,
                            String name, boolean active, Instant occurredAt) {

    /**
     * @param type     tipo de evento
     * @param customer cliente afectado, ya persistido
     * @return evento con identificador único y fecha actual
     */
    public static CustomerEvent of(CustomerEventType type, Customer customer) {
        return new CustomerEvent(UUID.randomUUID(), type, customer.getId(),
                customer.getName(), customer.isActive(), Instant.now());
    }

}
