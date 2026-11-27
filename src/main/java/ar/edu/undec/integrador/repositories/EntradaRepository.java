package ar.edu.undec.integrador.repositories;

import ar.edu.undec.integrador.models.Entrada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface EntradaRepository extends JpaRepository<Entrada, Long> {
    long countByEventoId(Long eventoId);

    long countByAsistenteId(Long asistenteId);

    List<Entrada> findByEventoId(Long eventoId);

    @Query("SELECT COUNT(e) FROM Entrada e WHERE e.eventoId = :eventoId AND e.estado <> ar.edu.undec.integrador.models.EstadoEntrada.ANULADA")
    long countEntradasActivas(@Param("eventoId") Long eventoId);

    @Query("SELECT COUNT(e) > 0 FROM Entrada e WHERE e.eventoId = :eventoId AND e.asistenteId = :asistenteId AND e.estado <> ar.edu.undec.integrador.models.EstadoEntrada.ANULADA")
    boolean existsEntradaActiva(@Param("eventoId") Long eventoId, @Param("asistenteId") Long asistenteId);
}