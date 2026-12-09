package com.l3vram.bank.customer.infrastructure.adapter.in.web;

import com.l3vram.bank.customer.domain.model.Customer;
import com.l3vram.bank.customer.domain.model.util.PageQuery;
import com.l3vram.bank.customer.domain.port.in.*;
import com.l3vram.bank.customer.infrastructure.adapter.in.web.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes")
public class CustomerController {

    private final CreateCustomerUseCase createCustomer;
    private final GetCustomerUseCase getCustomer;
    private final UpdateCustomerUseCase updateCustomer;
    private final DeleteCustomerUseCase deleteCustomer;

    public CustomerController(CreateCustomerUseCase createCustomer, GetCustomerUseCase getCustomer, UpdateCustomerUseCase updateCustomer, DeleteCustomerUseCase deleteCustomer) {
        this.createCustomer = createCustomer;
        this.getCustomer = getCustomer;
        this.updateCustomer = updateCustomer;
        this.deleteCustomer = deleteCustomer;
    }

    @PostMapping
    @Operation(summary = "Crear cliente")
    public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CreateCustomerRequest request) {
        Customer created = createCustomer.create(CustomerWebMapper.toCommand(request));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(created.getId()).toUri();
        return ResponseEntity.created(location).body(CustomerWebMapper.toResponse(created));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cliente por id")
    public CustomerResponse findById(@PathVariable Long id) {
        return CustomerWebMapper.toResponse(getCustomer.findById(id));
    }

    @GetMapping
    @Operation(summary = "Listar clientes paginados")
    public PageResponse<CustomerResponse> findAll(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
        return PageResponse.from(getCustomer.findAll(new PageQuery(page, size)).map(CustomerWebMapper::toResponse));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Reemplazar datos del cliente")
    public CustomerResponse update(@PathVariable Long id, @Valid @RequestBody UpdateCustomerRequest request) {
        return CustomerWebMapper.toResponse(updateCustomer.update(id, CustomerWebMapper.toCommand(request)));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Actualizar parcialmente el cliente")
    public CustomerResponse patch(@PathVariable Long id, @Valid @RequestBody PatchCustomerRequest request) {
        return CustomerWebMapper.toResponse(updateCustomer.patch(id, CustomerWebMapper.toCommand(request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar cliente (borrado lógico)")
    public void delete(@PathVariable Long id) {
        deleteCustomer.delete(id);
    }
}
