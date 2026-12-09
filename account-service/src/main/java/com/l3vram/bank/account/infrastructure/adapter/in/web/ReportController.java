package com.l3vram.bank.account.infrastructure.adapter.in.web;

import com.l3vram.bank.account.domain.port.in.GenerateReportUseCase;
import com.l3vram.bank.account.infrastructure.adapter.in.web.dto.ReportResponse;
import com.l3vram.bank.account.infrastructure.adapter.in.web.dto.mapper.ReportWebMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/reportes")
@Tag(name = "Reportes")
public class ReportController {

    private final GenerateReportUseCase generateReport;

    public ReportController(GenerateReportUseCase generateReport) {
        this.generateReport = generateReport;
    }

    @GetMapping
    @Operation(summary = "Estado de cuenta por cliente y rango de fechas")
    public ReportResponse generate(@RequestParam Long clienteId,
                                   @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaInicio,
                                   @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaFin) {
        return ReportWebMapper.toResponse(generateReport.generate(clienteId, fechaInicio, fechaFin));
    }
}
