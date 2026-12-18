package mx.midinero.midinero_api.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import mx.midinero.midinero_api.dto.MovimientoRequest;
import mx.midinero.midinero_api.dto.MovimientoResponse;
import mx.midinero.midinero_api.model.TipoMovimiento;
import mx.midinero.midinero_api.service.MovimientoService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Movimientos", description = "Registro y consulta de ingresos y gastos")
@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @PostMapping
    public ResponseEntity<MovimientoResponse> crear(@AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody MovimientoRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(movimientoService.crear(idUsuario(jwt), req));
    }

    @GetMapping
    public List<MovimientoResponse> listar(
            @AuthenticationPrincipal Jwt jwt,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            @RequestParam(required = false) Integer idCategoria,
            @RequestParam(required = false) TipoMovimiento tipo) {
        return movimientoService.listar(idUsuario(jwt), desde, hasta, idCategoria, tipo);
    }

    @GetMapping("/{id}")
    public MovimientoResponse obtener(@AuthenticationPrincipal Jwt jwt, @PathVariable Integer id) {
        return movimientoService.obtener(idUsuario(jwt), id);
    }

    @PutMapping("/{id}")
    public MovimientoResponse actualizar(@AuthenticationPrincipal Jwt jwt, @PathVariable Integer id,
            @Valid @RequestBody MovimientoRequest req) {
        return movimientoService.actualizar(idUsuario(jwt), id, req);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@AuthenticationPrincipal Jwt jwt, @PathVariable Integer id) {
        movimientoService.eliminar(idUsuario(jwt), id);
        return ResponseEntity.noContent().build();
    }

    private Integer idUsuario(Jwt jwt) {
        return Integer.valueOf(jwt.getSubject());
    }
}