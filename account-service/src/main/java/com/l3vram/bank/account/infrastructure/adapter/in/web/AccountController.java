package com.l3vram.bank.account.infrastructure.adapter.in.web;

import com.l3vram.bank.account.domain.model.util.PageQuery;
import com.l3vram.bank.account.domain.port.in.*;

import com.l3vram.bank.account.infrastructure.adapter.in.web.dto.*;
import com.l3vram.bank.account.infrastructure.adapter.in.web.dto.mapper.AccountWebMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/api/cuentas")
@Tag(name = "Cuentas")
public class AccountController {

    private final CreateAccountUseCase createAccount;
    private final GetAccountUseCase getAccount;
    private final UpdateAccountUseCase updateAccount;

    public AccountController(CreateAccountUseCase createAccount, GetAccountUseCase getAccount,
                             UpdateAccountUseCase updateAccount) {
        this.createAccount = createAccount;
        this.getAccount = getAccount;
        this.updateAccount = updateAccount;
    }

    @PostMapping
    @Operation(summary = "Crear cuenta")
    public ResponseEntity<AccountResponse> create(@Valid @RequestBody CreateAccountRequest request) {
        AccountResponse body = AccountWebMapper.toResponse(createAccount.create(AccountWebMapper.toCommand(request)));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(body.id()).toUri();
        return ResponseEntity.created(location).body(body);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cuenta por id")
    public AccountResponse findById(@PathVariable Long id) {
        return AccountWebMapper.toResponse(getAccount.findById(id));
    }

    @GetMapping
    @Operation(summary = "Listar cuentas paginadas")
    public PageResponse<AccountResponse> findAll(@RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "20") int size) {
        return PageResponse.from(getAccount.findAll(new PageQuery(page, size)).map(AccountWebMapper::toResponse));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Reemplazar tipo y estado de la cuenta")
    public AccountResponse update(@PathVariable Long id, @Valid @RequestBody UpdateAccountRequest request) {
        return AccountWebMapper.toResponse(updateAccount.update(id, AccountWebMapper.toCommand(request)));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Actualizar parcialmente la cuenta")
    public AccountResponse patch(@PathVariable Long id, @Valid @RequestBody PatchAccountRequest request) {
        return AccountWebMapper.toResponse(updateAccount.update(id, AccountWebMapper.toCommand(request)));
    }
}
