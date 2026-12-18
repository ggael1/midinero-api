package mx.midinero.midinero_api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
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

@Tag(name = "4. Movimientos", description = "Registrar, consultar, editar y borrar ingresos y gastos")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/movimientos")
public class MovimientoController {

    private final MovimientoService movimientoService;

    public MovimientoController(MovimientoService movimientoService) {
        this.movimientoService = movimientoService;
    }

    @Operation(summary = "Crear un movimiento", description = "El tipo (INGRESO o GASTO) debe coincidir con el de la categoría. Puedes usar una categoría base o una tuya.")
    @ApiResponse(responseCode = "201", description = "Movimiento creado")
    @ApiResponse(responseCode = "400", description = "Datos inválidos o tipo distinto al de la categoría")
    @ApiResponse(responseCode = "401", description = "Sin token o token vencido")
    @ApiResponse(responseCode = "404", description = "La categoría no existe o es de otro usuario")
    @PostMapping
    public ResponseEntity<MovimientoResponse> crear(@Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody MovimientoRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(movimientoService.crear(idUsuario(jwt), req));
    }

    @Operation(summary = "Listar mis movimientos", description = "Todos los filtros son opcionales. Déjalos vacíos para ver todos, del más reciente al más antiguo.")
    @ApiResponse(responseCode = "200", description = "Lista de movimientos (puede venir vacía)")
    @ApiResponse(responseCode = "400", description = "Fecha o tipo con formato inválido")
    @ApiResponse(responseCode = "401", description = "Sin token o token vencido")
    @GetMapping
    public List<MovimientoResponse> listar(
            @Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt,
            @Parameter(description = "Desde esta fecha, formato AAAA-MM-DD (ej. 2026-12-01)") @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @Parameter(description = "Hasta esta fecha, formato AAAA-MM-DD (ej. 2026-12-31)") @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            @Parameter(description = "Solo los de esta categoría (ej. 2)") @RequestParam(required = false) Integer idCategoria,
            @Parameter(description = "Solo INGRESO o solo GASTO") @RequestParam(required = false) TipoMovimiento tipo) {
        return movimientoService.listar(idUsuario(jwt), desde, hasta, idCategoria, tipo);
    }

    @Operation(summary = "Ver un movimiento")
    @ApiResponse(responseCode = "200", description = "El movimiento")
    @ApiResponse(responseCode = "401", description = "Sin token o token vencido")
    @ApiResponse(responseCode = "404", description = "No existe o es de otro usuario")
    @GetMapping("/{id}")
    public MovimientoResponse obtener(@Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt,
            @Parameter(description = "Id del movimiento (sale al crearlo o al listar)") @PathVariable Integer id) {
        return movimientoService.obtener(idUsuario(jwt), id);
    }

    @Operation(summary = "Editar un movimiento", description = "Se mandan todos los campos, igual que al crear.")
    @ApiResponse(responseCode = "200", description = "Movimiento actualizado")
    @ApiResponse(responseCode = "400", description = "Datos inválidos o tipo distinto al de la categoría")
    @ApiResponse(responseCode = "401", description = "Sin token o token vencido")
    @ApiResponse(responseCode = "404", description = "El movimiento o la categoría no existe o es de otro usuario")
    @PutMapping("/{id}")
    public MovimientoResponse actualizar(@Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt,
            @Parameter(description = "Id del movimiento a editar") @PathVariable Integer id,
            @Valid @RequestBody MovimientoRequest req) {
        return movimientoService.actualizar(idUsuario(jwt), id, req);
    }

    @Operation(summary = "Borrar un movimiento")
    @ApiResponse(responseCode = "204", description = "Borrado, sin cuerpo")
    @ApiResponse(responseCode = "401", description = "Sin token o token vencido")
    @ApiResponse(responseCode = "404", description = "No existe o es de otro usuario")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt,
            @Parameter(description = "Id del movimiento a borrar") @PathVariable Integer id) {
        movimientoService.eliminar(idUsuario(jwt), id);
        return ResponseEntity.noContent().build();
    }

    private Integer idUsuario(Jwt jwt) {
        return Integer.valueOf(jwt.getSubject());
    }
}