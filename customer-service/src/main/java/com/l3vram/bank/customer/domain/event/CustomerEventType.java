package com.l3vram.bank.customer.domain.event;

public enum CustomerEventType {
    CREATED("customer.created"),
    UPDATED("customer.updated"),
    DEACTIVATED("customer.deactivated");

    private final String routingKey;

    CustomerEventType(String routingKey) {
        this.routingKey = routingKey;
    }

    public String routingKey() {
        return routingKey;
    }
}
