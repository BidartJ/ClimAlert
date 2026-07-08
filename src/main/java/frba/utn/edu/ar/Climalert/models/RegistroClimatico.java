package frba.utn.edu.ar.Climalert.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
public class RegistroClimatico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double temperatura;
    private double humedad;
    private LocalDateTime fechaConsulta;

    public RegistroClimatico(double temperatura, double humedad, LocalDateTime fechaConsulta) {
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.fechaConsulta = fechaConsulta;
    }
}