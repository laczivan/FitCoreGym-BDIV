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
@Document(collection = "socios")
public class Socio {

    @Id
    private String id;
    private String matricula;
    private String nombre;
    private String correo;
    private String telefono;

    // Subdocumento embebido: permite consultar la vigencia en una sola operación
    private MembresiaActual membresiaActual;

    // Arreglo embebido de pagos realizados por el socio
    @Builder.Default
    private List<Pago> historialPagos = new ArrayList<>();

    @Builder.Default
    private Boolean activo = true;

    private LocalDateTime fechaEliminacion;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class MembresiaActual {
        private String planId;
        private String nombrePlan;
        private Double precioPagado;
        private LocalDateTime fechaInicio;
        private LocalDateTime fechaVencimiento;
        private String estado;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Pago {
        private LocalDateTime fechaPago;
        private Double monto;
        private String metodoPago;
        private String planNombre;
    }
}