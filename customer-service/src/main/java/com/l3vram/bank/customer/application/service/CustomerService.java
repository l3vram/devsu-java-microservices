package com.l3vram.bank.customer.application.service;

import com.l3vram.bank.customer.domain.event.CustomerEvent;
import com.l3vram.bank.customer.domain.event.CustomerEventType;
import com.l3vram.bank.customer.domain.exception.CustomerNotFoundException;
import com.l3vram.bank.customer.domain.exception.DuplicateIdentificationException;
import com.l3vram.bank.customer.domain.model.Customer;
import com.l3vram.bank.customer.domain.model.util.PageQuery;
import com.l3vram.bank.customer.domain.model.util.PageResult;
import com.l3vram.bank.customer.domain.port.in.*;
import com.l3vram.bank.customer.domain.port.out.CustomerEventPublisherPort;
import com.l3vram.bank.customer.domain.port.out.CustomerRepositoryPort;
import com.l3vram.bank.customer.domain.port.out.PasswordEncoderPort;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CustomerService implements CreateCustomerUseCase, GetCustomerUseCase,
        UpdateCustomerUseCase, DeleteCustomerUseCase {

    private final CustomerRepositoryPort repository;
    private final PasswordEncoderPort passwordEncoder;
    private final CustomerEventPublisherPort customerEventPublisher;

    public CustomerService(CustomerRepositoryPort repository, PasswordEncoderPort passwordEncoder, CustomerEventPublisherPort eventPublisher) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.customerEventPublisher = eventPublisher;
    }

    @Override
    public Customer create(CreateCustomerCommand command) {
        if (repository.existsByIdentification(command.identification())) {
            throw new DuplicateIdentificationException(command.identification());
        }
        Customer customer = Customer.create(command.name(), command.gender(), command.age(),
                command.identification(), command.address(), command.phone(),
                passwordEncoder.encode(command.password()));
        Customer savedCustomer = repository.save(customer);
        customerEventPublisher.publish(CustomerEvent.of(CustomerEventType.CREATED, savedCustomer));
        return savedCustomer;
    }

    @Override
    @Transactional(readOnly = true)
    public Customer findById(Long id) {
        return getExisting(id);
    }

    @Override
    @Transactional(readOnly = true)
    public PageResult<Customer> findAll(PageQuery pageQuery) {
        return repository.findAll(pageQuery);
    }

    @Override
    public Customer update(Long id, UpdateCustomerCommand command) {
        Customer customer = getExisting(id);
        ensureIdentificationAvailable(command.identification(), id);
        customer.updatePersonalData(command.name(), command.gender(), command.age(),
                command.identification(), command.address(), command.phone());
        customer.changePassword(passwordEncoder.encode(command.password()));
        applyStatus(customer, command.active());
        Customer updatedCustomer = repository.save(customer);
        //noti
        customerEventPublisher.publish(CustomerEvent.of(CustomerEventType.UPDATED, updatedCustomer));
        return updatedCustomer;
    }

    @Override
    public Customer patch(Long id, PatchCustomerCommand command) {
        Customer customer = getExisting(id);
        if (command.identification() != null) {
            ensureIdentificationAvailable(command.identification(), id);
        }
        customer.updatePersonalData(
                valueOr(command.name(), customer.getName()),
                valueOr(command.gender(), customer.getGender()),
                valueOr(command.age(), customer.getAge()),
                valueOr(command.identification(), customer.getIdentification()),
                valueOr(command.address(), customer.getAddress()),
                valueOr(command.phone(), customer.getPhone()));
        if (command.password() != null) {
            customer.changePassword(passwordEncoder.encode(command.password()));
        }
        if (command.active() != null) {
            applyStatus(customer, command.active());
        }
        Customer updatedCustomer = repository.save(customer);
        //noti
        customerEventPublisher.publish(CustomerEvent.of(CustomerEventType.UPDATED, updatedCustomer));
        return updatedCustomer;
    }

    @Override
    public void delete(Long id) {
        Customer customer = getExisting(id);
        customer.deactivate();
        //noti
        customerEventPublisher.publish(CustomerEvent.of(CustomerEventType.DEACTIVATED, repository.save(customer)));
    }

    private Customer getExisting(Long id) {
        return repository.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
    }

    private void ensureIdentificationAvailable(String identification, Long id) {
        if (repository.existsByIdentificationAndIdNot(identification, id)) {
            throw new DuplicateIdentificationException(identification);
        }
    }

    private static void applyStatus(Customer customer, boolean active) {
        if (active) {
            customer.activate();
        } else {
            customer.deactivate();
        }
    }

    private static <T> T valueOr(T value, T fallback) {
        return value != null ? value : fallback;
    }
}
