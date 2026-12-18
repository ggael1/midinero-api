package mx.midinero.midinero_api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import mx.midinero.midinero_api.model.TipoMovimiento;

public record MovimientoResponse(
        Integer id,
        Integer idCategoria,
        String categoria,
        TipoMovimiento tipo,
        BigDecimal monto,
        String descripcion,
        LocalDate fecha) {
}