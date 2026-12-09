package com.l3vram.bank.customer.domain.port.in;

import com.l3vram.bank.customer.domain.model.Customer;
import com.l3vram.bank.customer.domain.model.util.PageQuery;
import com.l3vram.bank.customer.domain.model.util.PageResult;

public interface GetCustomerUseCase {

    Customer findById(Long id);

    PageResult<Customer> findAll(PageQuery pageQuery);
}
