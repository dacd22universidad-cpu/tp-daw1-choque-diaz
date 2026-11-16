package ar.edu.undec.integrador.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ar.edu.undec.integrador.models.Entrada;
import ar.edu.undec.integrador.models.EstadoEntrada;
import ar.edu.undec.integrador.models.Evento;
import ar.edu.undec.integrador.repositories.EntradaRepository;
import ar.edu.undec.integrador.repositories.EventoRepository;

@Service
public class EntradaService {

    @Autowired
    private EntradaRepository entradaRepository;

    @Autowired
    private EventoRepository eventoRepository;

    public Entrada comprarEntrada(Long eventoId, Long asistenteId) {
        // 1. Buscar el evento
        Evento evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new RuntimeException("Evento no encontrado"));

        // 2. Regla de negocio: Verificar capacidad
        long entradasVendidas = entradaRepository.countByEventoId(eventoId);
        if (entradasVendidas >= evento.getCapacidad()) {
            throw new RuntimeException("El evento está agotado. Capacidad máxima alcanzada.");
        }

        // 3. Regla de negocio: Verificar que el usuario no tenga ya una entrada
        boolean yaCompro = entradaRepository.existsByEventoIdAndAsistenteId(eventoId, asistenteId);
        if (yaCompro) {
            throw new RuntimeException("El asistente ya posee una entrada para este evento (prohibida la reventa).");
        }

        // 4. Crear y guardar la entrada si pasó todas las validaciones
        Entrada nuevaEntrada = new Entrada();
        nuevaEntrada.setEventoId(eventoId);
        nuevaEntrada.setAsistenteId(asistenteId);
        nuevaEntrada.setEstado(EstadoEntrada.PAGADA); // Asignamos estado pagada por defecto
        
        return entradaRepository.save(nuevaEntrada);
    }
}