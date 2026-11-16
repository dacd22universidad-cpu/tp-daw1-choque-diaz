package ar.edu.undec.integrador.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ar.edu.undec.integrador.models.Entrada;

public interface EntradaRepository extends JpaRepository<Entrada, Long> {
    // Cuenta cuántas entradas ya se vendieron para un evento
    long countByEventoId(Long eventoId);
    
    // Verifica si un asistente ya compró entrada para ese evento
    boolean existsByEventoIdAndAsistenteId(Long eventoId, Long asistenteId);
}