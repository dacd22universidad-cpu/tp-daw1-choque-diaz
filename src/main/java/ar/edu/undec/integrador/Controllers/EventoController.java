package ar.edu.undec.integrador.controllers;

import ar.edu.undec.integrador.exceptions.ConflictException;
import ar.edu.undec.integrador.exceptions.NotFoundException;
import ar.edu.undec.integrador.models.Entrada;
import ar.edu.undec.integrador.models.Evento;
import ar.edu.undec.integrador.repositories.EntradaRepository;
import ar.edu.undec.integrador.repositories.EventoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/eventos")
public class EventoController {

    @Autowired
    private EventoRepository eventoRepository;

    @Autowired
    private EntradaRepository entradaRepository;

    @PostMapping
    public ResponseEntity<Evento> crearEvento(@Valid @RequestBody Evento evento) {
        evento.setId(null);
        Evento guardado = eventoRepository.save(evento);
        return ResponseEntity.created(URI.create("/api/eventos/" + guardado.getId())).body(guardado);
    }

    @GetMapping
    public List<Evento> listarEventos(@RequestParam(required = false) String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            return eventoRepository.findByNombreContainingIgnoreCase(nombre);
        }
        return eventoRepository.findAll();
    }

    @GetMapping("/{id}")
    public Evento obtenerEvento(@PathVariable Long id) {
        return eventoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Evento no encontrado con id: " + id));
    }

    @PutMapping("/{id}")
    public Evento actualizarEvento(@PathVariable Long id, @Valid @RequestBody Evento datos) {
        Evento existente = eventoRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Evento no encontrado con id: " + id));
        long activas = entradaRepository.countEntradasActivas(id);
        if (datos.getCapacidad() < activas) {
            throw new ConflictException("La capacidad no puede ser menor a las entradas activas (" + activas + ").");
        }
        existente.setNombre(datos.getNombre());
        existente.setFecha(datos.getFecha());
        existente.setCapacidad(datos.getCapacidad());
        existente.setPrecio(datos.getPrecio());
        return eventoRepository.save(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarEvento(@PathVariable Long id) {
        if (!eventoRepository.existsById(id)) {
            throw new NotFoundException("Evento no encontrado con id: " + id);
        }
        if (entradaRepository.countByEventoId(id) > 0) {
            throw new ConflictException("No se puede borrar un evento que tiene entradas.");
        }
        eventoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/entradas")
    public List<Entrada> listarEntradasDelEvento(@PathVariable Long id) {
        if (!eventoRepository.existsById(id)) {
            throw new NotFoundException("Evento no encontrado con id: " + id);
        }
        return entradaRepository.findByEventoId(id);
    }
}