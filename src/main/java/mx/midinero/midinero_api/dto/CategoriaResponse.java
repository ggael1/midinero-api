package mx.midinero.midinero_api.dto;

import mx.midinero.midinero_api.model.TipoMovimiento;

public record CategoriaResponse(Integer id, String nombre, TipoMovimiento tipo, boolean personalizada) {
}