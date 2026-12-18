package mx.midinero.midinero_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import mx.midinero.midinero_api.model.TipoMovimiento;

@Schema(description = "Datos para crear una categoría personalizada")
public record CategoriaRequest(

                @Schema(description = "Nombre de la categoría, máximo 80 caracteres", example = "Mascotas") @NotBlank(message = "El nombre es obligatorio") @Size(max = 80, message = "El nombre no puede pasar de 80 caracteres") String nombre,

                @Schema(description = "INGRESO o GASTO", example = "GASTO") @NotNull(message = "El tipo es obligatorio (INGRESO o GASTO)") TipoMovimiento tipo) {
}