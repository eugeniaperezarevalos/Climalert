package ar.edu.utn.frba.ddsi.climalert.schedulers;

import ar.edu.utn.frba.ddsi.climalert.models.Clima;
import ar.edu.utn.frba.ddsi.climalert.repositories.ClimaRepository;
import ar.edu.utn.frba.ddsi.climalert.services.AlertaService;
import ar.edu.utn.frba.ddsi.climalert.services.WeatherApiService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ClimaScheduler {
    private WeatherApiService weatherApiService;
    private ClimaRepository climaRepository;
    private AlertaService alertaService;

    public ClimaScheduler(WeatherApiService weatherApiService,
                          ClimaRepository climaRepository,
                          AlertaService alertaService) {
        this.weatherApiService = weatherApiService;
        this.climaRepository = climaRepository;
        this.alertaService = alertaService;
    }

    @Scheduled(fixedRate = 300000) // 5min
    public void obtenerYGuardarClima() {
        try {
            Clima clima = weatherApiService.obtenerClimaActual();
            climaRepository.guardar(clima);
            System.out.println("Clima guardado: " + clima.getTemperatura() + "°C, "
                    + clima.getHumedad() + "% de humedad");
        } catch (Exception e) {
            System.out.println("Error al consultar WeatherAPI: " + e.getMessage());
        }
    }

    @Scheduled(fixedRate = 60000) // 1min
    public void analizarClima() {
        alertaService.analizarUltimoClima();
    }
}