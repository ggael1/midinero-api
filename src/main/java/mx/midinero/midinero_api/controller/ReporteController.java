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

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @GetMapping("/mensual")
    public ResumenResponse mensual(@AuthenticationPrincipal Jwt jwt,
            @RequestParam int anio,
            @RequestParam int mes) {
        return reporteService.mensual(idUsuario(jwt), anio, mes);
    }

    @GetMapping("/periodo")
    public ResumenResponse periodo(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
        return reporteService.periodo(idUsuario(jwt), desde, hasta);
    }

    private Integer idUsuario(Jwt jwt) {
        return Integer.valueOf(jwt.getSubject());
    }
}