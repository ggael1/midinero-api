package mx.midinero.midinero_api.repository;

import java.util.List;
import java.util.Optional;
import mx.midinero.midinero_api.model.Categoria;
import mx.midinero.midinero_api.model.TipoMovimiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

    // Las base (sin dueño) más las del usuario
    @Query("select c from Categoria c "
            + "where c.idUsuario is null or c.idUsuario = :idUsuario "
            + "order by c.tipo, c.nombre")
    List<Categoria> findVisibles(@Param("idUsuario") Integer idUsuario);

    // Una categoría por id, solo si es base o del usuario
    @Query("select c from Categoria c "
            + "where c.id = :id and (c.idUsuario is null or c.idUsuario = :idUsuario)")
    Optional<Categoria> findVisiblePorId(@Param("id") Integer id,
            @Param("idUsuario") Integer idUsuario);

    // ¿Ya existe ese nombre y tipo entre las que el usuario ve?
    @Query("select count(c) > 0 from Categoria c "
            + "where lower(c.nombre) = lower(:nombre) and c.tipo = :tipo "
            + "and (c.idUsuario is null or c.idUsuario = :idUsuario)")
    boolean existeVisible(@Param("nombre") String nombre,
            @Param("tipo") TipoMovimiento tipo,
            @Param("idUsuario") Integer idUsuario);

    // ¿La categoría ya se usó en algún movimiento?
    @Query("select count(m) > 0 from Movimiento m where m.idCategoria = :idCategoria")
    boolean tieneMovimientos(@Param("idCategoria") Integer idCategoria);
}