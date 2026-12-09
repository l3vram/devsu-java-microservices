package com.l3vram.bank.customer.infrastructure.adapter.out.persistence;

import com.l3vram.bank.customer.domain.model.Customer;

final class CustomerPersistenceMapper {

    private CustomerPersistenceMapper() {
    }

    static CustomerEntity toEntity(Customer customer) {
        CustomerEntity entity = new CustomerEntity();
        entity.setId(customer.getId());
        entity.setName(customer.getName());
        entity.setGender(customer.getGender());
        entity.setAge(customer.getAge());
        entity.setIdentification(customer.getIdentification());
        entity.setAddress(customer.getAddress());
        entity.setPhone(customer.getPhone());
        entity.setPassword(customer.getPassword());
        entity.setActive(customer.isActive());
        return entity;
    }

    static Customer toDomain(CustomerEntity entity) {
        return Customer.restore(entity.getId(), entity.getName(), entity.getGender(),
                entity.getAge(), entity.getIdentification(), entity.getAddress(),
                entity.getPhone(), entity.getPassword(), entity.isActive());
    }
}
