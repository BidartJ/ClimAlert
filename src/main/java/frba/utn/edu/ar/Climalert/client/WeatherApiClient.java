package frba.utn.edu.ar.Climalert.client;

import frba.utn.edu.ar.Climalert.dto.WeatherResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WeatherApiClient {

    @Value("${weather.api.url}")
    private String apiUrl;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.location}")
    private String location;

    private final RestTemplate restTemplate;

    public WeatherApiClient() {
        this.restTemplate = new RestTemplate();
    }

    public WeatherResponseDTO obtenerClimaActual() {
        String urlCompleta = apiUrl + "?key=" + apiKey + "&q=" + location;
        return restTemplate.getForObject(urlCompleta, WeatherResponseDTO.class);
    }
}