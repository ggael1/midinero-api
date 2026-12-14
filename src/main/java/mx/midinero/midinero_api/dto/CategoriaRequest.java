package mx.midinero.midinero_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import mx.midinero.midinero_api.model.TipoMovimiento;

public record CategoriaRequest(

        @NotBlank(message = "El nombre es obligatorio") @Size(max = 80, message = "El nombre no puede pasar de 80 caracteres") String nombre,

        @NotNull(message = "El tipo es obligatorio (INGRESO o GASTO)") TipoMovimiento tipo) {
}