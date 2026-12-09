package com.l3vram.bank.customer.infrastructure.adapter.out.persistence;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer")
@PrimaryKeyJoinColumn(name = "person_id")
public class CustomerEntity extends PersonEntity {

    @Column(nullable = false, length = 100)
    private String password;

    @Column(nullable = false)
    private boolean active;

    public CustomerEntity() {
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
