import jakarta.persistence.*;

@Entity
public class Entrada {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long eventoId;

    private Long asistenteId;

    @Enumerated(EnumType.STRING)
    private EstadoEntrada estado = EstadoEntrada.RESERVADA;

    // Recordá generar los Getters y Setters
}