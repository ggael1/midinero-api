package mx.midinero.midinero_api.controller;

import jakarta.validation.Valid;
import mx.midinero.midinero_api.dto.LoginRequest;
import mx.midinero.midinero_api.dto.LoginResponse;
import mx.midinero.midinero_api.dto.RegistroRequest;
import mx.midinero.midinero_api.dto.UsuarioResponse;
import mx.midinero.midinero_api.service.AuthService;
import mx.midinero.midinero_api.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "1. Autenticación", description = "Crea tu cuenta e inicia sesión para obtener el token")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioService usuarioService;
    private final AuthService authService;

    public AuthController(UsuarioService usuarioService, AuthService authService) {
        this.usuarioService = usuarioService;
        this.authService = authService;
    }

    @Operation(summary = "Registrar una cuenta nueva")
    @ApiResponse(responseCode = "201", description = "Cuenta creada")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    @ApiResponse(responseCode = "409", description = "El correo ya está registrado")
    @PostMapping("/registro")
    public ResponseEntity<UsuarioResponse> registro(@Valid @RequestBody RegistroRequest request) {
        UsuarioResponse creado = usuarioService.registrar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @Operation(summary = "Iniciar sesión", description = "Copia el token de la respuesta y pégalo en el botón Authorize (sin la palabra Bearer).")
    @ApiResponse(responseCode = "200", description = "Devuelve el token")
    @ApiResponse(responseCode = "401", description = "Correo o contraseña incorrectos")

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}