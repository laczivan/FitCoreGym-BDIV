package mx.edu.itses.icz.fitcoregym.repository;

import mx.edu.itses.icz.fitcoregym.dto.SocioCatalogoDTO;
import mx.edu.itses.icz.fitcoregym.model.Socio;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface SocioRepository extends MongoRepository<Socio, String> {

    List<Socio> findByActivoTrue();

    // Proyección paginada en una sola consulta (excluye historialPagos para optimizar el listado)
    @Query(
            value = "{ 'activo': true }",
            fields = "{ 'matricula': 1, 'nombre': 1, 'correo': 1, 'telefono': 1, 'membresiaActual': 1 }"
    )
    Page<SocioCatalogoDTO> findCatalogoSociosActivos(Pageable pageable);

    boolean existsByMatriculaIgnoreCaseAndActivoTrue(String matricula);

    boolean existsByMatriculaIgnoreCaseAndIdNotAndActivoTrue(String matricula, String id);
}