package mx.midinero.midinero_api.controller;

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

@RestController
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public List<CategoriaResponse> listar(@AuthenticationPrincipal Jwt jwt,
            @RequestParam(required = false) TipoMovimiento tipo) {
        return categoriaService.listar(idUsuario(jwt), tipo);
    }

    @PostMapping
    public ResponseEntity<CategoriaResponse> crear(@AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CategoriaRequest request) {
        CategoriaResponse creada = categoriaService.crear(idUsuario(jwt), request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@AuthenticationPrincipal Jwt jwt, @PathVariable Integer id) {
        categoriaService.eliminar(idUsuario(jwt), id);
        return ResponseEntity.noContent().build();
    }

    private Integer idUsuario(Jwt jwt) {
        return Integer.valueOf(jwt.getSubject());
    }
}