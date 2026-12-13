package mx.midinero.midinero_api.repository;

import mx.midinero.midinero_api.model.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimientoRepository extends JpaRepository<Movimiento, Integer> {
}
