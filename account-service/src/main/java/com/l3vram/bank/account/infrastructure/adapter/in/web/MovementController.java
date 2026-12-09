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
@RequestMapping("/api/movimientos")
@Tag(name = "Movimientos")
public class MovementController {

    private final RegisterMovementUseCase registerMovement;
    private final GetMovementUseCase getMovement;
    private final ReverseMovementUseCase reverseMovement;

    public MovementController(RegisterMovementUseCase registerMovement, GetMovementUseCase getMovement,
                              ReverseMovementUseCase reverseMovement) {
        this.registerMovement = registerMovement;
        this.getMovement = getMovement;
        this.reverseMovement = reverseMovement;
    }

    @PostMapping
    @Operation(summary = "Registrar movimiento: valor positivo deposita, negativo retira")
    public ResponseEntity<MovementResponse> create(@Valid @RequestBody CreateMovementRequest request) {
        MovementResponse body = AccountWebMapper.toResponse(
                registerMovement.register(request.numeroCuenta(), request.valor()));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(body.id()).toUri();
        return ResponseEntity.created(location).body(body);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener movimiento por id")
    public MovementResponse findById(@PathVariable Long id) {
        return AccountWebMapper.toResponse(getMovement.findById(id));
    }

    @GetMapping
    @Operation(summary = "Listar movimientos paginados, opcionalmente por cuenta")
    public PageResponse<MovementResponse> findAll(@RequestParam(required = false) Long cuentaId,
                                                  @RequestParam(defaultValue = "0") int page,
                                                  @RequestParam(defaultValue = "20") int size) {
        return PageResponse.from(getMovement.findAll(cuentaId, new PageQuery(page, size))
                .map(AccountWebMapper::toResponse));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Revertir movimiento: crea un movimiento compensatorio")
    public ReversalResponse reverse(@PathVariable Long id, @Valid @RequestBody ReverseMovementRequest request) {
        return AccountWebMapper.toResponse(reverseMovement.reverse(id));
    }
}
