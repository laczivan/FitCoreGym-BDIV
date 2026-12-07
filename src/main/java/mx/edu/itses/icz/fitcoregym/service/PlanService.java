package mx.edu.itses.icz.fitcoregym.service;

import lombok.RequiredArgsConstructor;
import mx.edu.itses.icz.fitcoregym.dto.PlanCatalogoDTO;
import mx.edu.itses.icz.fitcoregym.model.Plan;
import mx.edu.itses.icz.fitcoregym.repository.PlanRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PlanService {

    private final PlanRepository planRepository;

    public List<Plan> obtenerPlanesActivos() {
        return planRepository.findByActivoTrue();
    }

    public List<PlanCatalogoDTO> obtenerCatalogoPlanesActivos() {
        return planRepository.findCatalogoPlanesActivos();
    }

    public Optional<Plan> obtenerPorId(String id) {
        return planRepository.findById(id);
    }

    public Plan crearPlan(String nombre, Double precio, Integer duracionDias, String beneficiosTexto) {
        Plan nuevoPlan = Plan.builder()
                .nombre(nombre.trim())
                .precio(precio)
                .duracionDias(duracionDias)
                .beneficios(parsearBeneficios(beneficiosTexto))
                .activo(true)
                .fechaEliminacion(null)
                .build();

        return planRepository.save(nuevoPlan);
    }

    public boolean actualizarPlan(String id, String nombre, Double precio, Integer duracionDias, String beneficiosTexto) {
        Optional<Plan> planOpt = planRepository.findById(id);
        if (planOpt.isEmpty()) {
            return false;
        }

        Plan planExistente = planOpt.get();
        planExistente.setNombre(nombre.trim());
        planExistente.setPrecio(precio);
        planExistente.setDuracionDias(duracionDias);
        planExistente.setBeneficios(parsearBeneficios(beneficiosTexto));

        planRepository.save(planExistente);
        return true;
    }

    public boolean eliminarPlanLogico(String id) {
        Optional<Plan> planOpt = planRepository.findById(id);
        if (planOpt.isEmpty()) {
            return false;
        }

        Plan plan = planOpt.get();
        plan.setActivo(false);
        plan.setFechaEliminacion(LocalDateTime.now());

        planRepository.save(plan);
        return true;
    }

    // Convierte el texto multilínea del modal en un arreglo limpio de beneficios para MongoDB
    private List<String> parsearBeneficios(String beneficiosTexto) {
        if (beneficiosTexto == null || beneficiosTexto.isBlank()) {
            return new ArrayList<>();
        }
        return Arrays.stream(beneficiosTexto.split("\\r?\\n"))
                .map(String::trim)
                .filter(linea -> !linea.isEmpty())
                .collect(Collectors.toCollection(ArrayList::new));
    }
}