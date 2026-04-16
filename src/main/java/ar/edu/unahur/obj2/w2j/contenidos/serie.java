package ar.edu.unahur.obj2.w2j.contenidos;

import java.util.List;

public class Serie extends Contenido {

    private List<Temporada> temporadas;

    public List<Temporada> getTemporadas() {
        return temporadas;
    }

    public Serie(String titulo, double costo, List<Temporada> temporadas) {
        super(titulo, costo);
        this.temporadas = temporadas;
    }

    @Override
    public Double getCosto() {
        Integer cantEpisodios = tempordas.stream().mapToInt(t->cantidadDeEpisodios).sum();
        Double costoTotal= temporadas.stream().mapToDouble(t -> t.costoTotal).sum();
        return costo + (costoTotal/cantEpisodios);    
    }
}