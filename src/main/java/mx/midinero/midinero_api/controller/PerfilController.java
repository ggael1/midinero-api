package mx.midinero.midinero_api.controller;

import java.util.Map;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "2. Perfil", description = "Datos del usuario que inició sesión")
@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/api/perfil")
public class PerfilController {

    @Operation(summary = "Ver mi perfil", description = "Necesita el token: primero inicia sesión y usa el botón Authorize.")
    @ApiResponse(responseCode = "200", description = "Id, nombre, correo y cuándo vence el token")
    @ApiResponse(responseCode = "401", description = "Sin token o token vencido")
    @GetMapping
    public Map<String, Object> perfil(@Parameter(hidden = true) @AuthenticationPrincipal Jwt jwt) {
        return Map.of(
                "id", jwt.getSubject(),
                "nombre", jwt.getClaimAsString("nombre"),
                "email", jwt.getClaimAsString("email"),
                "expira", String.valueOf(jwt.getExpiresAt()));
    }
}