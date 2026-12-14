package mx.midinero.midinero_api.controller;

import java.util.Map;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/perfil")
public class PerfilController {

    @GetMapping
    public Map<String, Object> perfil(@AuthenticationPrincipal Jwt jwt) {
        return Map.of(
                "id", jwt.getSubject(),
                "nombre", jwt.getClaimAsString("nombre"),
                "email", jwt.getClaimAsString("email"),
                "expira", String.valueOf(jwt.getExpiresAt()));
    }
}