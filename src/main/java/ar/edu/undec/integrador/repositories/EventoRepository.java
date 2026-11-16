package ar.edu.undec.integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ar.edu.undec.integrador.models.Evento;

public interface EventoRepository extends JpaRepository<Evento, Long> {
}