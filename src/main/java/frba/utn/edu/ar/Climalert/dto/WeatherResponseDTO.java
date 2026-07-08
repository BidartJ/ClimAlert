package frba.utn.edu.ar.Climalert.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record WeatherResponseDTO(CurrentData current) {

    public record CurrentData(
            @JsonProperty("temp_c") double temperatureC,
            int humidity
    ) {}
}