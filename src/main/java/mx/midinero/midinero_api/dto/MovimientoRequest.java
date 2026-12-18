package mx.midinero.midinero_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import mx.midinero.midinero_api.model.TipoMovimiento;

@Schema(description = "Datos para crear o editar un movimiento")
public record MovimientoRequest(
        @Schema(description = "Id de la categoría (2 = Comida)", example = "2") @NotNull(message = "La categoría es obligatoria") Integer idCategoria,

        @Schema(description = "INGRESO o GASTO; debe coincidir con el de la categoría", example = "GASTO") @NotNull(message = "El tipo es obligatorio (INGRESO o GASTO)") TipoMovimiento tipo,

        @Schema(description = "Monto en pesos, mayor a 0 y con máximo 2 decimales", example = "150.50") @NotNull(message = "El monto es obligatorio") @Positive(message = "El monto debe ser mayor a 0") @Digits(integer = 10, fraction = 2, message = "El monto admite máximo 2 decimales") BigDecimal monto,

        @Schema(description = "Nota opcional, máximo 300 caracteres", example = "Tacos") @Size(max = 300, message = "La descripción admite máximo 300 caracteres") String descripcion,

        @Schema(description = "Fecha del movimiento (AAAA-MM-DD)", example = "2026-12-16") @NotNull(message = "La fecha es obligatoria") LocalDate fecha) {
}