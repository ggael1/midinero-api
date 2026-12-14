package mx.midinero.midinero_api.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Comparator;
import java.util.List;
import mx.midinero.midinero_api.dto.CategoriaResumen;
import mx.midinero.midinero_api.dto.ResumenResponse;
import mx.midinero.midinero_api.exception.SolicitudInvalidaException;
import mx.midinero.midinero_api.model.TipoMovimiento;
import mx.midinero.midinero_api.repository.ReporteRepository;
import mx.midinero.midinero_api.repository.ReporteRepository.TotalCategoria;
import org.springframework.stereotype.Service;

@Service
public class ReporteService {

    private final ReporteRepository reporteRepository;

    public ReporteService(ReporteRepository reporteRepository) {
        this.reporteRepository = reporteRepository;
    }

    public ResumenResponse mensual(Integer idUsuario, int anio, int mes) {
        if (mes < 1 || mes > 12) {
            throw new SolicitudInvalidaException("El mes debe estar entre 1 y 12");
        }
        if (anio < 2000 || anio > 2100) {
            throw new SolicitudInvalidaException("El año debe estar entre 2000 y 2100");
        }
        YearMonth periodo = YearMonth.of(anio, mes);
        return resumen(idUsuario, periodo.atDay(1), periodo.atEndOfMonth());
    }

    public ResumenResponse periodo(Integer idUsuario, LocalDate desde, LocalDate hasta) {
        if (desde.isAfter(hasta)) {
            throw new SolicitudInvalidaException("La fecha 'desde' no puede ser posterior a 'hasta'");
        }
        return resumen(idUsuario, desde, hasta);
    }

    private ResumenResponse resumen(Integer idUsuario, LocalDate desde, LocalDate hasta) {
        List<TotalCategoria> filas = reporteRepository.totalesPorCategoria(idUsuario, desde, hasta);

        BigDecimal ingresos = sumar(filas, TipoMovimiento.INGRESO);
        BigDecimal gastos = sumar(filas, TipoMovimiento.GASTO);

        List<CategoriaResumen> detalle = filas.stream()
                .map(f -> new CategoriaResumen(
                        f.getIdCategoria(),
                        f.getCategoria(),
                        f.getTipo(),
                        f.getTotal(),
                        f.getMovimientos(),
                        porcentaje(f.getTotal(), f.getTipo() == TipoMovimiento.INGRESO ? ingresos : gastos)))
                .toList();

        String mayorGasto = filas.stream()
                .filter(f -> f.getTipo() == TipoMovimiento.GASTO)
                .max(Comparator.comparing(TotalCategoria::getTotal))
                .map(TotalCategoria::getCategoria)
                .orElse(null);

        return new ResumenResponse(desde, hasta, ingresos, gastos,
                ingresos.subtract(gastos), mayorGasto, detalle);
    }

    private BigDecimal sumar(List<TotalCategoria> filas, TipoMovimiento tipo) {
        return filas.stream()
                .filter(f -> f.getTipo() == tipo)
                .map(TotalCategoria::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private BigDecimal porcentaje(BigDecimal parte, BigDecimal total) {
        if (total.signum() == 0) {
            return BigDecimal.ZERO;
        }
        return parte.multiply(BigDecimal.valueOf(100)).divide(total, 1, RoundingMode.HALF_UP);
    }
}