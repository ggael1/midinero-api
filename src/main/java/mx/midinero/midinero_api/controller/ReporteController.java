package mx.midinero.midinero_api.controller;

import java.time.LocalDate;
import mx.midinero.midinero_api.dto.ResumenResponse;
import mx.midinero.midinero_api.service.ReporteService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "5. Reportes", description = "Ingresos, gastos, balance y gasto por categoría")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @Operation(summary = "Reporte de un mes", description = "Total de ingresos, gastos y balance del mes, y cuánto se gastó en cada categoría.")
    @ApiResponse(responseCode = "200", description = "Resumen del mes")
    @ApiResponse(responseCode = "400", description = "Mes fuera de 1 a 12")
    @ApiResponse(responseCode = "401", description = "Sin token o token vencido")
    @GetMapping("/mensual")
    public ResumenResponse mensual(@Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt,
            @Parameter(description = "Año", example = "2026") @RequestParam int anio,
            @Parameter(description = "Mes de 1 a 12", example = "12") @RequestParam int mes) {
        return reporteService.mensual(idUsuario(jwt), anio, mes);
    }

    @Operation(summary = "Reporte de un rango de fechas", description = "El mismo resumen que el mensual, pero entre las dos fechas que elijas (incluidas).")
    @ApiResponse(responseCode = "200", description = "Resumen del periodo")
    @ApiResponse(responseCode = "400", description = "La fecha desde es posterior a hasta, o una fecha tiene formato inválido")
    @ApiResponse(responseCode = "401", description = "Sin token o token vencido")
    @GetMapping("/periodo")
    public ResumenResponse periodo(
            @Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt,
            @Parameter(description = "Desde (AAAA-MM-DD)", example = "2026-12-01") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @Parameter(description = "Hasta (AAAA-MM-DD)", example = "2026-12-31") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return reporteService.periodo(idUsuario(jwt), desde, hasta);
    }

    private Integer idUsuario(Jwt jwt) {
        return Integer.valueOf(jwt.getSubject());
    }
}