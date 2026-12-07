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
@Document(collection = "planes")
public class Plan {

    @Id
    private String id;
    private String nombre;
    private Double precio;
    private Integer duracionDias;

    @Builder.Default
    private List<String> beneficios = new ArrayList<>();

    @Builder.Default
    private Boolean activo = true;

    private LocalDateTime fechaEliminacion;
}