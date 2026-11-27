package ar.edu.undec.integrador.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Asistente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "no debe estar vacÃ­o")
    private String nombre;

    @NotBlank(message = "no debe estar vacÃ­o")
    @Email(message = "debe ser un email vÃ¡lido")
    private String email;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}