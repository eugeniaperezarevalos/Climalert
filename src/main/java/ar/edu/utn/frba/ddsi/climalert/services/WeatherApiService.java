package ar.edu.utn.frba.ddsi.climalert.services;

import ar.edu.utn.frba.ddsi.climalert.models.Clima;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class WeatherApiService {

    private RestTemplate restTemplate;

    @Value("${weatherapi.url}")
    private String url;

    @Value("${weatherapi.key}")
    private String apiKey;

    @Value("${weatherapi.ubicacion}")
    private String ubicacion;

    public WeatherApiService() {
        this.restTemplate = new RestTemplate();
    }

    public Clima obtenerClimaActual() {
        String urlCompleta = url + "/current.json?key=" + apiKey + "&q=" + ubicacion;

        Map respuesta = restTemplate.getForObject(urlCompleta, Map.class);

        Map location = (Map) respuesta.get("location");
        Map current = (Map) respuesta.get("current");
        Map condition = (Map) current.get("condition");

        return new Clima(
                location.get("name").toString(),
                Double.parseDouble(current.get("temp_c").toString()),
                Double.parseDouble(current.get("feelslike_c").toString()),
                (int) Double.parseDouble(current.get("humidity").toString()),
                Double.parseDouble(current.get("wind_kph").toString()),
                condition.get("text").toString()
        );
    }
}