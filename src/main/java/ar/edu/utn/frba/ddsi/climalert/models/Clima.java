package ar.edu.utn.frba.ddsi.climalert.models;

import lombok.Getter;
import java.time.LocalDateTime;

@Getter
public class Clima {

    private String ubicacion;
    private double temperatura;
    private double sensacionTermica;
    private int humedad;
    private double viento;
    private String condicion;
    private LocalDateTime fechaDeRegistro;

    public Clima(String ubicacion, double temperatura, double sensacionTermica,
                 int humedad, double viento, String condicion) {
        this.ubicacion = ubicacion;
        this.temperatura = temperatura;
        this.sensacionTermica = sensacionTermica;
        this.humedad = humedad;
        this.viento = viento;
        this.condicion = condicion;
        this.fechaDeRegistro = LocalDateTime.now();
    }

    public String detalleCompletoClima() {
        return "Ubicacion: " + ubicacion + "\n"
                + "Temperatura: " + temperatura + "°C\n"
                + "Sensacion termica: " + sensacionTermica + "°C\n"
                + "Humedad: " + humedad + "%\n"
                + "Viento: " + viento + " km/h\n"
                + "Condicion: " + condicion + "\n"
                + "Fecha de registro: " + fechaDeRegistro;
    }
}