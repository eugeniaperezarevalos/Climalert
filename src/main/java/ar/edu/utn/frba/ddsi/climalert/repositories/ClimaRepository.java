package ar.edu.utn.frba.ddsi.climalert.repositories;

import ar.edu.utn.frba.ddsi.climalert.models.Clima;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ClimaRepository {

    private List<Clima> climas;

    public ClimaRepository() {
        this.climas = new ArrayList<>();
    }

    public void guardar(Clima clima) {
        climas.add(clima);
    }

    public Clima obtenerUltimoClima() {
        if (climas.isEmpty()) {
            return null;
        }
        return climas.get(climas.size() - 1);
    }

    public List<Clima> obtenerTodos() {
        return climas;
    }
}