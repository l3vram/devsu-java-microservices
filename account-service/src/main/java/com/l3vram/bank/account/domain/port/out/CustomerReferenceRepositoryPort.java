package com.l3vram.bank.account.domain.port.out;

import com.l3vram.bank.account.domain.model.CustomerReference;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface CustomerReferenceRepositoryPort {

    Optional<CustomerReference> findById(Long customerId);

    void save(CustomerReference customer);

    List<CustomerReference> findAllByIds(Collection<Long> customerIds);
}
