import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
public class Evento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombre;

    @NotNull
    @Future
    private LocalDateTime fecha;

    @NotNull
    @Positive
    private Integer capacidad;

    @NotNull
    @Min(0)
    private Double precio;

    // Para generar los Getters y Setters:
    // Clic derecho en el código > Acción de código (Source Action) > Generar Getters y Setters
}