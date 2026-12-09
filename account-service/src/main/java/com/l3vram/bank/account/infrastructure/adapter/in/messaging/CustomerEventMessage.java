package com.l3vram.bank.account.infrastructure.adapter.in.messaging;

import java.time.Instant;
import java.util.UUID;

public record CustomerEventMessage(
        UUID eventId, String type, Long customerId,
        String name, boolean active, Instant occurredAt) {
}
