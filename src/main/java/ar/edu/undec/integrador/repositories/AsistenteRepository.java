package ar.edu.undec.integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ar.edu.undec.integrador.models.Asistente;

public interface AsistenteRepository extends JpaRepository<Asistente, Long> {
}