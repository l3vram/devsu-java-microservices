package com.l3vram.bank.account.domain.model;

import java.time.Instant;

public record CustomerReference(Long customerId, String name, boolean active, Instant updatedAt) {

    /**
     * @param occurredAt fecha del evento recibido
     * @return true si el evento es más reciente que la copia local
     */
    public boolean isOlderThan(Instant occurredAt) {
        return updatedAt == null || occurredAt.isAfter(updatedAt);
    }
}
