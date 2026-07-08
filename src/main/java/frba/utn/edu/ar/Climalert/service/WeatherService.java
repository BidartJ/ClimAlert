package frba.utn.edu.ar.Climalert.service;

import frba.utn.edu.ar.Climalert.client.WeatherApiClient;
import frba.utn.edu.ar.Climalert.dto.WeatherResponseDTO;
import frba.utn.edu.ar.Climalert.models.RegistroClimatico;
import frba.utn.edu.ar.Climalert.repository.RegistroClimaticoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final WeatherApiClient weatherApiClient;
    private final RegistroClimaticoRepository repository;

    public void registrarClimaActual() {
        System.out.println("Buscando clima...");

        try {
            WeatherResponseDTO response = weatherApiClient.obtenerClimaActual();

            if (response != null && response.current() != null) {
                double temperatura = response.current().temperatureC();
                double humedad = response.current().humidity();

                RegistroClimatico nuevoRegistro = new RegistroClimatico(
                        temperatura,
                        humedad,
                        LocalDateTime.now()
                );

                repository.save(nuevoRegistro);

                System.out.println("Registro guardado: " + temperatura + "°C, " + humedad + "% humedad.");
            }
        } catch (Exception e) {
            System.err.println("Error al obtener el clima: " + e.getMessage());
        }
    }
}