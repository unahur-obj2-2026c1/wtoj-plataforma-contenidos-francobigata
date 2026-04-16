package ar.edu.unahur.obj2.w2j.contenidos;
import java.util.List;

public class Temporada {
    private Integer numero;
    List<Episodio> episodios;


    public Integer getNumero() {
        return numero;
    }
    public List<Episodio> getEpisodios() {
        return episodios;
    }

    public Double costo(){
        return episodios.stream().mapToDouble(e -> e.getCosto()).average().orElse(0.0);
    }

    public Double getCosto(){
        return episodios.stream().mapToDouble(e -> e.getCosto()).sum();
    }

    public Integer cantidadDeEpisodios() {
        return episodios.size();
    }
}
