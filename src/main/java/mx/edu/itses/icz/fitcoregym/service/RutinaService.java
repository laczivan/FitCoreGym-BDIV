package mx.edu.itses.icz.fitcoregym.service;

import lombok.RequiredArgsConstructor;
import mx.edu.itses.icz.fitcoregym.model.Rutina;
import mx.edu.itses.icz.fitcoregym.repository.RutinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class RutinaService {

    private final RutinaRepository rutinaRepository;

    public List<Rutina> obtenerRutinasActivas() {
        return rutinaRepository.findByActivaTrue();
    }

    public List<Rutina> obtenerRutinasPorSocio(String socioId) {
        return rutinaRepository.findBySocioIdAndActivaTrue(socioId);
    }

    public Optional<Rutina> obtenerPorId(String id) {
        return rutinaRepository.findById(id);
    }
}