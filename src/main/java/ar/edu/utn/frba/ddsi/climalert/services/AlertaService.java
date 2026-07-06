package ar.edu.utn.frba.ddsi.climalert.services;

import ar.edu.utn.frba.ddsi.climalert.models.Clima;
import ar.edu.utn.frba.ddsi.climalert.repositories.ClimaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AlertaService {

    private static final double TEMPERATURA_CRITICA = 35;
    //private static final double TEMPERATURA_CRITICA = 5;

    private static final int HUMEDAD_CRITICA = 60;

    private static final List<String> DESTINATARIOS = List.of(
    //        "mail_prueba",
            "admin@clima.com",
            "emergencias@clima.com",
            "meteorologia@clima.com"
    );

    private ClimaRepository climaRepository;
    private EmailService emailService;

    public AlertaService(ClimaRepository climaRepository, EmailService emailService) {
        this.climaRepository = climaRepository;
        this.emailService = emailService;
    }

    public void analizarUltimoClima() {
        Clima ultimoClima = climaRepository.obtenerUltimoClima();

        if (ultimoClima == null) {
            return;
        }
        if (esCondicionCritica(ultimoClima)) {
            generarAlerta(ultimoClima);
        }
    }

    // temperatura > 35 y humedad > 60
    private boolean esCondicionCritica(Clima clima) {
        return clima.getTemperatura() > TEMPERATURA_CRITICA
                && clima.getHumedad() > HUMEDAD_CRITICA;
    }

    private void generarAlerta(Clima clima) {
        String asunto = "ALERTA CLIMATICA - " + clima.getUbicacion();
        String mensaje = "Se detectaron condiciones climaticas criticas.\n\n"
                + clima.detalleCompletoClima();

        for (String destinatario : DESTINATARIOS) {
            emailService.enviar(destinatario, asunto, mensaje);
        }
    }
}