package ar.edu.undec.integrador.controllers;

import ar.edu.undec.integrador.exceptions.ConflictException;
import ar.edu.undec.integrador.exceptions.NotFoundException;
import ar.edu.undec.integrador.models.Asistente;
import ar.edu.undec.integrador.repositories.AsistenteRepository;
import ar.edu.undec.integrador.repositories.EntradaRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/asistentes")
public class AsistenteController {

    @Autowired
    private AsistenteRepository asistenteRepository;

    @Autowired
    private EntradaRepository entradaRepository;

    @PostMapping
    public ResponseEntity<Asistente> crearAsistente(@Valid @RequestBody Asistente asistente) {
        asistente.setId(null);
        Asistente guardado = asistenteRepository.save(asistente);
        return ResponseEntity.created(URI.create("/api/asistentes/" + guardado.getId())).body(guardado);
    }

    @GetMapping
    public List<Asistente> listarAsistentes() {
        return asistenteRepository.findAll();
    }

    @GetMapping("/{id}")
    public Asistente obtenerAsistente(@PathVariable Long id) {
        return asistenteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Asistente no encontrado con id: " + id));
    }

    @PutMapping("/{id}")
    public Asistente actualizarAsistente(@PathVariable Long id, @Valid @RequestBody Asistente datos) {
        Asistente existente = asistenteRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Asistente no encontrado con id: " + id));
        existente.setNombre(datos.getNombre());
        existente.setEmail(datos.getEmail());
        return asistenteRepository.save(existente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrarAsistente(@PathVariable Long id) {
        if (!asistenteRepository.existsById(id)) {
            throw new NotFoundException("Asistente no encontrado con id: " + id);
        }
        if (entradaRepository.countByAsistenteId(id) > 0) {
            throw new ConflictException("No se puede borrar un asistente que tiene entradas registradas.");
        }
        asistenteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}