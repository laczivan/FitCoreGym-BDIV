package mx.edu.itses.icz.fitcoregym.dto;

import mx.edu.itses.icz.fitcoregym.model.Socio;

import java.time.LocalDateTime;

public record SocioCatalogoDTO(
        String id,
        String matricula,
        String nombre,
        String correo,
        String telefono,
        Socio.MembresiaActual membresiaActual
) {
    public String estadoVigencia() {
        if (membresiaActual == null || membresiaActual.getFechaVencimiento() == null) {
            return "Sin membresía";
        }
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime vencimiento = membresiaActual.getFechaVencimiento();

        if (vencimiento.isBefore(ahora)) {
            return "Vencida";
        }
        if (!vencimiento.isAfter(ahora.plusDays(7))) {
            return "Próxima a vencer";
        }
        return "Vigente";
    }
}