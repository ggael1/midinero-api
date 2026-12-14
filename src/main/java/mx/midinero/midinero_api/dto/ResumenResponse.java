package mx.midinero.midinero_api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record ResumenResponse(
        LocalDate desde,
        LocalDate hasta,
        BigDecimal totalIngresos,
        BigDecimal totalGastos,
        BigDecimal balance,
        String categoriaMayorGasto,
        List<CategoriaResumen> porCategoria) {
}