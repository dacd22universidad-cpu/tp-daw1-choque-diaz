public Entrada comprarEntrada(Long eventoId, Long asistenteId) {
        Evento evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        // Usamos las consultas nuevas que ignoran las entradas anuladas
        long entradasActivas = entradaRepository.countEntradasActivas(eventoId);
        if (entradasActivas >= evento.getCapacidad()) {
            throw new RuntimeException("El evento está agotado. Capacidad máxima alcanzada.");
        }

        boolean yaTieneActiva = entradaRepository.existsEntradaActiva(eventoId, asistenteId);
        if (yaTieneActiva) {
            throw new RuntimeException("El asistente ya posee una entrada activa para este evento.");
        }

        Entrada nuevaEntrada = new Entrada();
        nuevaEntrada.setEventoId(eventoId);
        nuevaEntrada.setAsistenteId(asistenteId);
        // CORRECCIÓN: El PDF exige que nazca como RESERVADA
        nuevaEntrada.setEstado(EstadoEntrada.RESERVADA); 
        
        return entradaRepository.save(nuevaEntrada);
    }