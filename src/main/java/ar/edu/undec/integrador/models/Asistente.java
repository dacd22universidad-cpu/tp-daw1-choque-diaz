import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Asistente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String nombre;

    @NotBlank
    @Email
    private String email;

    // Recordá generar los Getters y Setters
}