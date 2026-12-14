package mx.midinero.midinero_api.dto;

public record LoginResponse(String token, String tipo, long expiraEnSegundos) {
}