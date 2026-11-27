package ar.edu.undec.integrador.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
public class Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "no debe estar vacÃ­o")
    private String nombre;

    @NotNull(message = "no debe ser nulo")
    @Future(message = "debe ser una fecha futura")
    private LocalDateTime fecha;

    @NotNull(message = "no debe ser nulo")
    @Positive(message = "debe ser mayor a 0")
    private Integer capacidad;

    @NotNull(message = "no debe ser nulo")
    @PositiveOrZero(message = "debe ser 0 o mayor")
    private Double precio;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
}