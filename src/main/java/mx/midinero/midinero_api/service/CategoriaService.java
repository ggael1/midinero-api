package mx.midinero.midinero_api.service;

import java.util.List;
import mx.midinero.midinero_api.dto.CategoriaRequest;
import mx.midinero.midinero_api.dto.CategoriaResponse;
import mx.midinero.midinero_api.exception.ConflictoException;
import mx.midinero.midinero_api.exception.RecursoNoEncontradoException;
import mx.midinero.midinero_api.model.Categoria;
import mx.midinero.midinero_api.model.TipoMovimiento;
import mx.midinero.midinero_api.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<CategoriaResponse> listar(Integer idUsuario, TipoMovimiento tipo) {
        return categoriaRepository.findVisibles(idUsuario).stream()
                .filter(c -> tipo == null || c.getTipo() == tipo)
                .map(this::aRespuesta)
                .toList();
    }

    public CategoriaResponse crear(Integer idUsuario, CategoriaRequest request) {
        String nombre = request.nombre().trim();

        if (categoriaRepository.existeVisible(nombre, request.tipo(), idUsuario)) {
            throw new ConflictoException(
                    "Ya existe una categoría de tipo " + request.tipo() + " llamada " + nombre);
        }

        Categoria categoria = new Categoria();
        categoria.setIdUsuario(idUsuario);
        categoria.setNombre(nombre);
        categoria.setTipo(request.tipo());

        return aRespuesta(categoriaRepository.save(categoria));
    }

    public void eliminar(Integer idUsuario, Integer id) {
        Categoria categoria = categoriaRepository.findById(id)
                .filter(c -> idUsuario.equals(c.getIdUsuario()))
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe una categoría tuya con el id " + id));

        if (categoriaRepository.tieneMovimientos(id)) {
            throw new ConflictoException(
                    "No se puede eliminar: la categoría ya tiene movimientos registrados");
        }

        categoriaRepository.delete(categoria);
    }

    private CategoriaResponse aRespuesta(Categoria c) {
        return new CategoriaResponse(c.getId(), c.getNombre(), c.getTipo(), c.getIdUsuario() != null);
    }
}