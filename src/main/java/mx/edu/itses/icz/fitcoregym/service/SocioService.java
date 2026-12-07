package mx.edu.itses.icz.fitcoregym.service;

import lombok.RequiredArgsConstructor;
import mx.edu.itses.icz.fitcoregym.dto.SocioCatalogoDTO;
import mx.edu.itses.icz.fitcoregym.model.Plan;
import mx.edu.itses.icz.fitcoregym.model.Socio;
import mx.edu.itses.icz.fitcoregym.repository.PlanRepository;
import mx.edu.itses.icz.fitcoregym.repository.SocioRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SocioService {

    private final SocioRepository socioRepository;
    private final PlanRepository planRepository;

    public List<Socio> obtenerSociosActivos() {
        return socioRepository.findByActivoTrue();
    }

    public Page<SocioCatalogoDTO> obtenerCatalogoSociosActivos(Pageable pageable) {
        return socioRepository.findCatalogoSociosActivos(pageable);
    }

    public Optional<Socio> obtenerPorId(String id) {
        return socioRepository.findById(id);
    }

    public Socio crearSocio(
            String matricula,
            String nombre,
            String correo,
            String telefono,
            String planId,
            String metodoPago
    ) {
        String matriculaLimpia = matricula.trim().toUpperCase();
        if (socioRepository.existsByMatriculaIgnoreCaseAndActivoTrue(matriculaLimpia)) {
            throw new IllegalArgumentException("Ya existe un socio activo registrado con la matrícula " + matriculaLimpia + ".");
        }

        Plan plan = planRepository.findById(planId)
                .orElseThrow(() -> new IllegalArgumentException("El plan seleccionado no existe o no está disponible."));

        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime fechaVencimiento = ahora.plusDays(plan.getDuracionDias());

        Socio.MembresiaActual membresiaActual = Socio.MembresiaActual.builder()
                .planId(plan.getId())
                .nombrePlan(plan.getNombre())
                .precioPagado(plan.getPrecio())
                .fechaInicio(ahora)
                .fechaVencimiento(fechaVencimiento)
                .estado("Vigente")
                .build();

        Socio.Pago pagoInicial = Socio.Pago.builder()
                .fechaPago(ahora)
                .monto(plan.getPrecio())
                .metodoPago((metodoPago != null && !metodoPago.isBlank()) ? metodoPago : "Efectivo")
                .planNombre(plan.getNombre())
                .build();

        Socio nuevoSocio = Socio.builder()
                .matricula(matriculaLimpia)
                .nombre(nombre.trim())
                .correo(correo.trim())
                .telefono(telefono.trim())
                .membresiaActual(membresiaActual)
                .historialPagos(new ArrayList<>(List.of(pagoInicial)))
                .activo(true)
                .fechaEliminacion(null)
                .build();

        return socioRepository.save(nuevoSocio);
    }

    public boolean actualizarSocio(
            String id,
            String matricula,
            String nombre,
            String correo,
            String telefono
    ) {
        Optional<Socio> socioOpt = socioRepository.findById(id);
        if (socioOpt.isEmpty()) {
            return false;
        }

        String matriculaLimpia = matricula.trim().toUpperCase();
        if (socioRepository.existsByMatriculaIgnoreCaseAndIdNotAndActivoTrue(matriculaLimpia, id)) {
            throw new IllegalArgumentException("Ya existe otro socio activo con la matrícula " + matriculaLimpia + ".");
        }

        Socio socioExistente = socioOpt.get();
        socioExistente.setMatricula(matriculaLimpia);
        socioExistente.setNombre(nombre.trim());
        socioExistente.setCorreo(correo.trim());
        socioExistente.setTelefono(telefono.trim());

        socioRepository.save(socioExistente);
        return true;
    }

    public boolean eliminarSocioLogico(String id) {
        Optional<Socio> socioOpt = socioRepository.findById(id);
        if (socioOpt.isEmpty()) {
            return false;
        }

        Socio socio = socioOpt.get();
        socio.setActivo(false);
        socio.setFechaEliminacion(LocalDateTime.now());

        socioRepository.save(socio);
        return true;
    }
}