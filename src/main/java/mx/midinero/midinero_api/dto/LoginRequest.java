package mx.midinero.midinero_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Credenciales para iniciar sesión")
public record LoginRequest(

                @Schema(description = "Correo de la cuenta", example = "demo@correo.com") @NotBlank(message = "El correo es obligatorio") String email,

                @Schema(description = "Contraseña de la cuenta", example = "Demo12345") @NotBlank(message = "La contraseña es obligatoria") String password) {
}