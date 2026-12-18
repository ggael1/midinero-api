package mx.midinero.midinero_api.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import mx.midinero.midinero_api.model.Movimiento;
import mx.midinero.midinero_api.model.TipoMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MovimientoRepository extends JpaRepository<Movimiento, Integer> {

    Optional<Movimiento> findByIdAndIdUsuario(Integer id, Integer idUsuario);

    @Query("select m from Movimiento m where m.idUsuario = :idUsuario "
            + "and (:desde is null or m.fecha >= :desde) "
            + "and (:hasta is null or m.fecha <= :hasta) "
            + "and (:idCategoria is null or m.idCategoria = :idCategoria) "
            + "and (:tipo is null or m.tipo = :tipo) "
            + "order by m.fecha desc, m.id desc")
    List<Movimiento> buscar(@Param("idUsuario") Integer idUsuario,
            @Param("desde") LocalDate desde,
            @Param("hasta") LocalDate hasta,
            @Param("idCategoria") Integer idCategoria,
            @Param("tipo") TipoMovimiento tipo);
}