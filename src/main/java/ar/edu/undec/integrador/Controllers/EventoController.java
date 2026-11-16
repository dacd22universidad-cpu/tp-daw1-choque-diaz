package ar.edu.undec.integrador.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

import ar.edu.undec.integrador.models.Evento;
import ar.edu.undec.integrador.repositories.EventoRepository;

@RestController
@RequestMapping("/eventos")
public class EventoController {

    @Autowired
    private EventoRepository eventoRepository;

    @PostMapping
    public Evento crearEvento(@Valid @RequestBody Evento evento) {
        return eventoRepository.save(evento);
    }

    @GetMapping
    public List<Evento> listarEventos() {
        return eventoRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Evento obtenerEvento(@PathVariable Long id) {
        return eventoRepository.findById(id).orElseThrow(() -> new RuntimeException("Evento no encontrado"));
    }
}