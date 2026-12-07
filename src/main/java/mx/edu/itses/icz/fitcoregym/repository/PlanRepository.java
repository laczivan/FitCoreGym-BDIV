package mx.edu.itses.icz.fitcoregym.repository;

import mx.edu.itses.icz.fitcoregym.dto.PlanCatalogoDTO;
import mx.edu.itses.icz.fitcoregym.model.Plan;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface PlanRepository extends MongoRepository<Plan, String> {

    List<Plan> findByActivoTrue();

    // Proyección directa en MongoDB: solo consulta documentos activos y devuelve los campos del DTO
    @Query(
            value = "{ 'activo': true }",
            fields = "{ 'nombre': 1, 'precio': 1, 'duracionDias': 1, 'beneficios': 1 }"
    )
    List<PlanCatalogoDTO> findCatalogoPlanesActivos();
}