package ar.edu.undec.integrador.controllers;

import ar.edu.undec.integrador.exceptions.NotFoundException;
import ar.edu.undec.integrador.models.Entrada;
import ar.edu.undec.integrador.repositories.EntradaRepository;
import ar.edu.undec.integrador.services.EntradaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/entradas")
public class EntradaController {

    @Autowired
    private EntradaService entradaService;

    @Autowired
    private EntradaRepository entradaRepository;

    @PostMapping
    public ResponseEntity<Entrada> comprarEntrada(@Valid @RequestBody Entrada request) {
        Entrada nuevaEntrada = entradaService.comprarEntrada(request.getEventoId(), request.getAsistenteId());
        return ResponseEntity.created(URI.create("/api/entradas/" + nuevaEntrada.getId())).body(nuevaEntrada);
    }

    @GetMapping
    public List<Entrada> listarEntradas() {
        return entradaRepository.findAll();
    }

    @GetMapping("/{id}")
    public Entrada obtenerEntrada(@PathVariable Long id) {
        return entradaRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Entrada no encontrada con id: " + id));
    }

    @PatchMapping("/{id}/estado")
    public Entrada cambiarEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String estado = body != null ? body.get("estado") : null;
        return entradaService.cambiarEstado(id, estado);
    }
}