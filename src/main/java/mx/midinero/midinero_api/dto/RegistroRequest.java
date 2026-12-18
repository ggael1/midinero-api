package mx.midinero.midinero_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Datos para crear una cuenta")
public record RegistroRequest(

                @Schema(description = "Nombre del usuario", example = "Profe Demo") @NotBlank(message = "El nombre es obligatorio") @Size(max = 100, message = "El nombre no puede pasar de 100 caracteres") String nombre,

                @Schema(description = "Correo, debe ser único", example = "demo@correo.com") @NotBlank(message = "El correo es obligatorio") @Email(message = "El correo no tiene un formato válido") @Size(max = 150, message = "El correo no puede pasar de 150 caracteres") String email,

                @Schema(description = "Entre 8 y 72 caracteres", example = "Demo12345") @NotBlank(message = "La contraseña es obligatoria") @Size(min = 8, max = 72, message = "La contraseña debe tener entre 8 y 72 caracteres") String password) {
}