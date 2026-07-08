package frba.utn.edu.ar.Climalert.scheduler;

import frba.utn.edu.ar.Climalert.service.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClimaScheduler {

    private final WeatherService weatherService;
    @Scheduled(fixedRate = 300000)
    public void programarBusquedaClima() {
        weatherService.registrarClimaActual();
    }
}