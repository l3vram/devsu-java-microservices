package com.l3vram.bank.customer.infrastructure.adapter.in.web;

import com.l3vram.bank.customer.domain.model.Customer;
import com.l3vram.bank.customer.domain.port.in.CreateCustomerCommand;
import com.l3vram.bank.customer.domain.port.in.PatchCustomerCommand;
import com.l3vram.bank.customer.domain.port.in.UpdateCustomerCommand;
import com.l3vram.bank.customer.infrastructure.adapter.in.web.dto.CreateCustomerRequest;
import com.l3vram.bank.customer.infrastructure.adapter.in.web.dto.CustomerResponse;
import com.l3vram.bank.customer.infrastructure.adapter.in.web.dto.PatchCustomerRequest;
import com.l3vram.bank.customer.infrastructure.adapter.in.web.dto.UpdateCustomerRequest;

final class CustomerWebMapper {

    private CustomerWebMapper() {
    }

    static CreateCustomerCommand toCommand(CreateCustomerRequest r) {
        return new CreateCustomerCommand(r.nombre(), r.genero(), r.edad(), r.identificacion(),
                r.direccion(), r.telefono(), r.contrasena());
    }

    static UpdateCustomerCommand toCommand(UpdateCustomerRequest r) {
        return new UpdateCustomerCommand(r.nombre(), r.genero(), r.edad(), r.identificacion(),
                r.direccion(), r.telefono(), r.contrasena(), r.estado());
    }

    static PatchCustomerCommand toCommand(PatchCustomerRequest r) {
        return new PatchCustomerCommand(r.nombre(), r.genero(), r.edad(), r.identificacion(),
                r.direccion(), r.telefono(), r.contrasena(), r.estado());
    }

    static CustomerResponse toResponse(Customer c) {
        return new CustomerResponse(c.getId(), c.getName(), c.getGender(), c.getAge(),
                c.getIdentification(), c.getAddress(), c.getPhone(), c.isActive());
    }
}
