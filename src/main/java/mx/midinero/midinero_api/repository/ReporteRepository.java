package mx.midinero.midinero_api.repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import mx.midinero.midinero_api.model.Movimiento;
import mx.midinero.midinero_api.model.TipoMovimiento;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

public interface ReporteRepository extends Repository<Movimiento, Integer> {

    @Query("select c.id as idCategoria, c.nombre as categoria, m.tipo as tipo, "
            + "sum(m.monto) as total, count(m) as movimientos "
            + "from Movimiento m join Categoria c on c.id = m.idCategoria "
            + "where m.idUsuario = :idUsuario and m.fecha between :desde and :hasta "
            + "group by c.id, c.nombre, m.tipo "
            + "order by m.tipo, sum(m.monto) desc")
    List<TotalCategoria> totalesPorCategoria(@Param("idUsuario") Integer idUsuario,
            @Param("desde") LocalDate desde,
            @Param("hasta") LocalDate hasta);

    interface TotalCategoria {
        Integer getIdCategoria();

        String getCategoria();

        TipoMovimiento getTipo();

        BigDecimal getTotal();

        Long getMovimientos();
    }
}