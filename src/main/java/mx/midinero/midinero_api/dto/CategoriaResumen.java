package mx.midinero.midinero_api.dto;

import java.math.BigDecimal;
import mx.midinero.midinero_api.model.TipoMovimiento;

public record CategoriaResumen(
        Integer idCategoria,
        String categoria,
        TipoMovimiento tipo,
        BigDecimal total,
        long movimientos,
        BigDecimal porcentaje) {
}