package mx.midinero.midinero_api.repository;

import mx.midinero.midinero_api.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
