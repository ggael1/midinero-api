package mx.midinero.midinero_api.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import mx.midinero.midinero_api.dto.CategoriaRequest;
import mx.midinero.midinero_api.dto.CategoriaResponse;
import mx.midinero.midinero_api.model.TipoMovimiento;
import mx.midinero.midinero_api.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "3. Categorías", description = "Categorías base (de todos) y personalizadas (tuyas)")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @Operation(summary = "Listar categorías base y propias", description = "Deja el tipo vacío para ver todas. Usa el id de aquí al crear un movimiento.")
    @ApiResponse(responseCode = "200", description = "Lista de categorías")
    @ApiResponse(responseCode = "401", description = "Sin token o token vencido")
    @GetMapping
    public List<CategoriaResponse> listar(@Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt,
            @Parameter(description = "Solo INGRESO o solo GASTO") @RequestParam(required = false) TipoMovimiento tipo) {
        return categoriaService.listar(idUsuario(jwt), tipo);
    }

    @Operation(summary = "Crear una categoría personalizada", description = "Solo la ve el usuario que la crea.")
    @ApiResponse(responseCode = "201", description = "Categoría creada")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    @ApiResponse(responseCode = "401", description = "Sin token o token vencido")
    @ApiResponse(responseCode = "409", description = "Ya tienes una categoría con ese nombre")
    @PostMapping
    public ResponseEntity<CategoriaResponse> crear(@Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CategoriaRequest request) {
        CategoriaResponse creada = categoriaService.crear(idUsuario(jwt), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @Operation(summary = "Borrar una categoría propia", description = "No se pueden borrar las categorías base ni una categoría que ya tiene movimientos.")
    @ApiResponse(responseCode = "204", description = "Borrada, sin cuerpo")
    @ApiResponse(responseCode = "401", description = "Sin token o token vencido")
    @ApiResponse(responseCode = "404", description = "No existe, es una categoría base o es de otro usuario")
    @ApiResponse(responseCode = "409", description = "La categoría tiene movimientos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt,
            @Parameter(description = "Id de la categoría a borrar (sale al crearla o al listar)") @PathVariable Integer id) {
        categoriaService.eliminar(idUsuario(jwt), id);
        return ResponseEntity.noContent().build();
    }

    private Integer idUsuario(Jwt jwt) {
        return Integer.valueOf(jwt.getSubject());
    }
}