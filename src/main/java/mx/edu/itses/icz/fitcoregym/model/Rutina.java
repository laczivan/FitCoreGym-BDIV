package mx.edu.itses.icz.fitcoregym.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "rutinas")
public class Rutina {

    @Id
    private String id;

    // Referencia al _id del documento Socio
    private String socioId;

    private String nombre;
    private String nivelDificultad;
    private String objetivo;

    // Arreglo embebido de ejercicios
    @Builder.Default
    private List<Ejercicio> ejercicios = new ArrayList<>();

    @Builder.Default
    private Boolean activa = true;

    private LocalDateTime fechaEliminacion;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Ejercicio {
        private String nombre;
        private String grupoMuscular;
        private Integer series;
        private String repeticiones;
        private Integer descansoSegundos;
    }
}