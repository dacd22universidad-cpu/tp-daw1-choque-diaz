package ar.edu.undec.integrador.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

import ar.edu.undec.integrador.models.Asistente;
import ar.edu.undec.integrador.repositories.AsistenteRepository;

@RestController
@RequestMapping("/asistentes")
public class AsistenteController {

    @Autowired
    private AsistenteRepository asistenteRepository;

    @PostMapping
    public Asistente crearAsistente(@Valid @RequestBody Asistente asistente) {
        return asistenteRepository.save(asistente);
    }

    @GetMapping
    public List<Asistente> listarAsistentes() {
        return asistenteRepository.findAll();
    }
    
    @GetMapping("/{id}")
    public Asistente obtenerAsistente(@PathVariable Long id) {
        return asistenteRepository.findById(id).orElseThrow(() -> new RuntimeException("Asistente no encontrado"));
    }
}