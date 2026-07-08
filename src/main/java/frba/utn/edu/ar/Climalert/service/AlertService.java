package frba.utn.edu.ar.Climalert.service;

import frba.utn.edu.ar.Climalert.models.RegistroClimatico;
import frba.utn.edu.ar.Climalert.repository.RegistroClimaticoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AlertService {

    private final RegistroClimaticoRepository repository;
    private final EmailService emailService;

    @Scheduled(fixedRate = 60000)
    public void procesarAlertasMeteorologicas() {
        System.out.println("Analizando la última información del clima...");

        Optional<RegistroClimatico> ultimoRegistro = repository.findTopByOrderByFechaConsultaDesc();

        if (ultimoRegistro.isPresent()) {
            RegistroClimatico clima = ultimoRegistro.get();
            if (clima.getTemperatura() > 35 && clima.getHumedad() > 60) {
                System.out.println("Condiciones criticas detectadas. Enviando correos...");
                emailService.enviarAlerta(clima);
            }

        } else {
            System.out.println("No hay datos climaticos guardados para analizar.");
        }
    }
}