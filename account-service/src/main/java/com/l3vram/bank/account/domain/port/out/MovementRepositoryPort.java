package com.l3vram.bank.account.domain.port.out;

import com.l3vram.bank.account.domain.model.Movement;
import com.l3vram.bank.account.domain.model.util.PageQuery;
import com.l3vram.bank.account.domain.model.util.PageResult;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface MovementRepositoryPort {

    Movement save(Movement movement);

    Optional<Movement> findById(Long id);

    PageResult<Movement> findAll(PageQuery pageQuery);

    PageResult<Movement> findAllByAccountId(Long accountId, PageQuery pageQuery);

    /**
     * @param from inicio del rango, inclusive
     * @param to   fin del rango, exclusivo
     * @return movimientos de las cuentas indicadas en el rango, ordenados por fecha
     */
    List<Movement> findAllByAccountIdsAndDateRange(Collection<Long> accountIds, Instant from, Instant to);
}
