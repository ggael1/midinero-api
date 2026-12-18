package mx.midinero.midinero_api.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import mx.midinero.midinero_api.model.TipoMovimiento;

public record MovimientoRequest(
                @NotNull(message = "La categoría es obligatoria") Integer idCategoria,

                @NotNull(message = "El tipo es obligatorio (INGRESO o GASTO)") TipoMovimiento tipo,

                @NotNull(message = "El monto es obligatorio") @Positive(message = "El monto debe ser mayor a 0") @Digits(integer = 10, fraction = 2, message = "El monto admite máximo 2 decimales") BigDecimal monto,

                @Size(max = 300, message = "La descripción admite máximo 300 caracteres") String descripcion,

                @NotNull(message = "La fecha es obligatoria") LocalDate fecha) {
}