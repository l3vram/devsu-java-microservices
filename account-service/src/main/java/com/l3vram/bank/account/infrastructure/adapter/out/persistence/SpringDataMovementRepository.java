package com.l3vram.bank.account.infrastructure.adapter.out.persistence;

import com.l3vram.bank.account.infrastructure.adapter.out.persistence.entity.MovementEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Collection;
import java.util.List;

public interface SpringDataMovementRepository extends JpaRepository<MovementEntity, Long> {

    Page<MovementEntity> findAllByAccountId(Long accountId, Pageable pageable);

    @Query("""
            select m from MovementEntity m
            where m.accountId in :accountIds
              and m.date >= :from and m.date < :to
            order by m.date asc, m.id asc
            """)
    List<MovementEntity> findForReport(
            @Param("accountIds") Collection<Long> accountIds,
            @Param("from") Instant from,
            @Param("to") Instant to);
}


