package mx.edu.itses.icz.fitcoregym.repository;

import mx.edu.itses.icz.fitcoregym.model.Rutina;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RutinaRepository extends MongoRepository<Rutina, String> {

    List<Rutina> findByActivaTrue();

    List<Rutina> findBySocioIdAndActivaTrue(String socioId);
}