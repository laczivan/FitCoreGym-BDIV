package mx.edu.itses.icz.fitcoregym.dto;

import java.util.List;

public record PlanCatalogoDTO(
        String id,
        String nombre,
        Double precio,
        Integer duracionDias,
        List<String> beneficios
) {
}