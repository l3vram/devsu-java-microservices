package com.l3vram.bank.account.infrastructure.adapter.out.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;


@Entity
@Table(name = "customer_reference")
public class CustomerReferenceEntity {

    @Id
    private Long customerId;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false)
    private boolean active;

    @Column(nullable = false)
    private Instant updatedAt;

    protected CustomerReferenceEntity() {
    }

    public CustomerReferenceEntity(Long customerId, String name, boolean active, Instant updatedAt) {
        this.customerId = customerId;
        this.name = name;
        this.active = active;
        this.updatedAt = updatedAt;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
