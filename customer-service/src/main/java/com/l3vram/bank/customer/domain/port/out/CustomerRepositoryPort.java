package com.l3vram.bank.customer.domain.port.out;

import com.l3vram.bank.customer.domain.model.Customer;
import com.l3vram.bank.customer.domain.model.util.PageQuery;
import com.l3vram.bank.customer.domain.model.util.PageResult;

import java.util.Optional;

public interface CustomerRepositoryPort {

    Customer save(Customer customer);

    Optional<Customer> findById(Long id);

    PageResult<Customer> findAll(PageQuery pageQuery);

    boolean existsByIdentification(String identification);

    boolean existsByIdentificationAndIdNot(String identification, Long id);

    void deleteById(Long id);
}
