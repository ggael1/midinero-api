package mx.midinero.midinero_api.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import mx.midinero.midinero_api.dto.MovimientoRequest;
import mx.midinero.midinero_api.dto.MovimientoResponse;
import mx.midinero.midinero_api.exception.RecursoNoEncontradoException;
import mx.midinero.midinero_api.exception.SolicitudInvalidaException;
import mx.midinero.midinero_api.model.Categoria;
import mx.midinero.midinero_api.model.Movimiento;
import mx.midinero.midinero_api.model.TipoMovimiento;
import mx.midinero.midinero_api.repository.CategoriaRepository;
import mx.midinero.midinero_api.repository.MovimientoRepository;
import org.springframework.stereotype.Service;

@Service
public class MovimientoService {

    private final MovimientoRepository movimientoRepository;
    private final CategoriaRepository categoriaRepository;

    public MovimientoService(MovimientoRepository movimientoRepository,
            CategoriaRepository categoriaRepository) {
        this.movimientoRepository = movimientoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public MovimientoResponse crear(Integer idUsuario, MovimientoRequest req) {
        Categoria categoria = validarCategoria(idUsuario, req);
        Movimiento m = new Movimiento();
        m.setIdUsuario(idUsuario);
        copiarDatos(m, req);
        return aRespuesta(movimientoRepository.save(m), categoria.getNombre());
    }

    public List<MovimientoResponse> listar(Integer idUsuario, LocalDate desde, LocalDate hasta,
            Integer idCategoria, TipoMovimiento tipo) {
        if (desde != null && hasta != null && desde.isAfter(hasta)) {
            throw new SolicitudInvalidaException("La fecha 'desde' no puede ser posterior a 'hasta'");
        }
        Map<Integer, String> nombres = categoriaRepository.findVisibles(idUsuario).stream()
                .collect(Collectors.toMap(Categoria::getId, Categoria::getNombre));
        return movimientoRepository.buscar(idUsuario, desde, hasta, idCategoria, tipo).stream()
                .map(m -> aRespuesta(m, nombres.get(m.getIdCategoria())))
                .toList();
    }

    public MovimientoResponse obtener(Integer idUsuario, Integer id) {
        Movimiento m = buscarPropio(idUsuario, id);
        return aRespuesta(m, nombreCategoria(m.getIdCategoria()));
    }

    public MovimientoResponse actualizar(Integer idUsuario, Integer id, MovimientoRequest req) {
        Movimiento m = buscarPropio(idUsuario, id);
        Categoria categoria = validarCategoria(idUsuario, req);
        copiarDatos(m, req);
        return aRespuesta(movimientoRepository.save(m), categoria.getNombre());
    }

    public void eliminar(Integer idUsuario, Integer id) {
        movimientoRepository.delete(buscarPropio(idUsuario, id));
    }

    // ---------- reglas ----------

    private Movimiento buscarPropio(Integer idUsuario, Integer id) {
        return movimientoRepository.findByIdAndIdUsuario(id, idUsuario)
                .orElseThrow(() -> new RecursoNoEncontradoException("Movimiento no encontrado"));
    }

    private Categoria validarCategoria(Integer idUsuario, MovimientoRequest req) {
        Categoria categoria = categoriaRepository.findVisiblePorId(req.idCategoria(), idUsuario)
                .orElseThrow(() -> new RecursoNoEncontradoException("La categoría no existe"));
        if (categoria.getTipo() != req.tipo()) {
            throw new SolicitudInvalidaException("El tipo " + req.tipo()
                    + " no coincide con la categoría '" + categoria.getNombre()
                    + "', que es de tipo " + categoria.getTipo());
        }
        return categoria;
    }

    private void copiarDatos(Movimiento m, MovimientoRequest req) {
        m.setIdCategoria(req.idCategoria());
        m.setTipo(req.tipo());
        m.setMonto(req.monto());
        m.setDescripcion(req.descripcion());
        m.setFecha(req.fecha());
    }

    private String nombreCategoria(Integer idCategoria) {
        return categoriaRepository.findById(idCategoria).map(Categoria::getNombre).orElse(null);
    }

    private MovimientoResponse aRespuesta(Movimiento m, String categoria) {
        return new MovimientoResponse(m.getId(), m.getIdCategoria(), categoria, m.getTipo(),
                m.getMonto(), m.getDescripcion(), m.getFecha());
    }
}