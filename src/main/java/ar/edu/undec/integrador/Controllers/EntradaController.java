package ar.edu.undec.integrador.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import ar.edu.undec.integrador.models.Entrada;
import ar.edu.undec.integrador.repositories.EntradaRepository;
import ar.edu.undec.integrador.services.EntradaService;

@RestController
@RequestMapping("/entradas")
public class EntradaController {

    @Autowired
    private EntradaService entradaService;

    @Autowired
    private EntradaRepository entradaRepository;

    @PostMapping
    public ResponseEntity<?> comprarEntrada(@RequestBody Entrada request) {
        try {
            // Llamamos al servicio con las reglas de negocio
            Entrada nuevaEntrada = entradaService.comprarEntrada(request.getEventoId(), request.getAsistenteId());
            return ResponseEntity.ok(nuevaEntrada);
        } catch (RuntimeException e) {
            // Si falla alguna validación, devolvemos un error 400 (Bad Request)
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public List<Entrada> listarEntradas() {
        return entradaRepository.findAll();
    }
}