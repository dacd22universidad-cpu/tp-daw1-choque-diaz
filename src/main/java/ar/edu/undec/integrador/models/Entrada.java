package ar.edu.undec.integrador.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

@Entity
public class Entrada {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "no debe ser nulo")
    private Long eventoId;

    @NotNull(message = "no debe ser nulo")
    private Long asistenteId;

    @Enumerated(EnumType.STRING)
    private EstadoEntrada estado = EstadoEntrada.RESERVADA;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEventoId() { return eventoId; }
    public void setEventoId(Long eventoId) { this.eventoId = eventoId; }

    public Long getAsistenteId() { return asistenteId; }
    public void setAsistenteId(Long asistenteId) { this.asistenteId = asistenteId; }

    public EstadoEntrada getEstado() { return estado; }
    public void setEstado(EstadoEntrada estado) { this.estado = estado; }
}