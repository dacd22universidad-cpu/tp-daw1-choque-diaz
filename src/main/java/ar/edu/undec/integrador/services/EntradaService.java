package ar.edu.undec.integrador.services;

import ar.edu.undec.integrador.exceptions.BadRequestException;
import ar.edu.undec.integrador.exceptions.ConflictException;
import ar.edu.undec.integrador.exceptions.NotFoundException;
import ar.edu.undec.integrador.models.Entrada;
import ar.edu.undec.integrador.models.EstadoEntrada;
import ar.edu.undec.integrador.models.Evento;
import ar.edu.undec.integrador.repositories.AsistenteRepository;
import ar.edu.undec.integrador.repositories.EntradaRepository;
import ar.edu.undec.integrador.repositories.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EntradaService {

    @Autowired
    private EntradaRepository entradaRepository;

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private AsistenteRepository asistenteRepository;

    @Transactional
    public Entrada comprarEntrada(Long eventoId, Long asistenteId) {
        Evento evento = eventoRepository.findById(eventoId)
                .orElseThrow(() -> new NotFoundException("Evento no encontrado con id: " + eventoId));

        if (!asistenteRepository.existsById(asistenteId)) {
            throw new NotFoundException("Asistente no encontrado con id: " + asistenteId);
        }

        long entradasActivas = entradaRepository.countEntradasActivas(eventoId);
        if (entradasActivas >= evento.getCapacidad()) {
            throw new ConflictException("El evento está agotado. Capacidad máxima alcanzada.");
        }

        if (entradaRepository.existsEntradaActiva(eventoId, asistenteId)) {
            throw new ConflictException("El asistente ya posee una entrada activa para este evento.");
        }

        Entrada nuevaEntrada = new Entrada();
        nuevaEntrada.setEventoId(eventoId);
        nuevaEntrada.setAsistenteId(asistenteId);
        nuevaEntrada.setEstado(EstadoEntrada.RESERVADA);

        return entradaRepository.save(nuevaEntrada);
    }

    @Transactional
    public Entrada cambiarEstado(Long id, String estadoTexto) {
        if (estadoTexto == null || estadoTexto.isBlank()) {
            throw new BadRequestException("El campo 'estado' es obligatorio.");
        }

        EstadoEntrada nuevoEstado;
        try {
            nuevoEstado = EstadoEntrada.valueOf(estadoTexto.trim());
        } catch (IllegalArgumentException e) {
            throw new BadRequestException("Estado inválido: " + estadoTexto);
        }

        Entrada entrada = entradaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Entrada no encontrada con id: " + id));

        EstadoEntrada actual = entrada.getEstado();
        boolean permitida = (actual == EstadoEntrada.RESERVADA && (nuevoEstado == EstadoEntrada.PAGADA || nuevoEstado == EstadoEntrada.ANULADA))
                || (actual == EstadoEntrada.PAGADA && (nuevoEstado == EstadoEntrada.USADA || nuevoEstado == EstadoEntrada.ANULADA));

        if (!permitida) {
            throw new ConflictException("Transición no permitida de " + actual + " a " + nuevoEstado);
        }

        entrada.setEstado(nuevoEstado);
        return entradaRepository.save(entrada);
    }
}