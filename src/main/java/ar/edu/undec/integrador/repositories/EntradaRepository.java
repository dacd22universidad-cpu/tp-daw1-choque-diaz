@Query("SELECT COUNT(e) FROM Entrada e WHERE e.eventoId = :eventoId AND e.estado != 'ANULADA'")
    long countEntradasActivas(Long eventoId);
    
    @Query("SELECT COUNT(e) > 0 FROM Entrada e WHERE e.eventoId = :eventoId AND e.asistenteId = :asistenteId AND e.estado != 'ANULADA'")
    boolean existsEntradaActiva(Long eventoId, Long asistenteId);