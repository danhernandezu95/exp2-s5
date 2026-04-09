package cl.duoc.app_exp2_s5.services;

import java.util.List;

import cl.duoc.app_exp2_s5.model.Pelicula;

public interface PeliculaService {
    List<Pelicula> getAllPeliculas();
    List<Pelicula> getPeliculaByID(Iterable<Long> id);
    Pelicula createPelicula(Pelicula nuevo);
    Pelicula modifyPelicula(Pelicula nuevo);
    Pelicula detelePelicula(Long id);
}
