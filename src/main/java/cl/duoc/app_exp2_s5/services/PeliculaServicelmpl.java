package cl.duoc.app_exp2_s5.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cl.duoc.app_exp2_s5.model.Pelicula;
import cl.duoc.app_exp2_s5.repository.PeliculaRepository;

@Service
public class PeliculaServicelmpl implements PeliculaService {
    
    @Autowired
    private PeliculaRepository peliculaRepository;

    @Override
    public List<Pelicula> getAllPeliculas() {
        return peliculaRepository.findAll();
    }

    @Override
    public List<Pelicula> getPeliculaByID(Iterable<Long> id) {
        return peliculaRepository.findAllById(id);
    }

    @Override
    public Pelicula createPelicula(Pelicula nuevo) {
        return peliculaRepository.saveAndFlush(nuevo);
    }

    @Override
    public Pelicula modifyPelicula(Pelicula nuevo) {
        Optional<Pelicula> ret = Optional.of(new Pelicula());
        if(peliculaRepository.existsById(nuevo.getPeliculaID())) {
            ret = peliculaRepository.findById(nuevo.getPeliculaID());
            ret.get().setAnio(nuevo.getAnio());
            ret.get().setDirector(nuevo.getDirector());
            ret.get().setGenero(nuevo.getGenero());
            ret.get().setTitulo(nuevo.getTitulo());
            ret.get().setSinopsis(nuevo.getSinopsis());
            return peliculaRepository.saveAndFlush(ret.get());
        }
        return ret.get();
    }

    @Override
    public Pelicula detelePelicula(Long id) {
        Optional<Pelicula> ret = Optional.of(new Pelicula());
        if(peliculaRepository.existsById(id)) {
            ret = peliculaRepository.findById(id);
            ret.get().setIsValid(false);
            return peliculaRepository.saveAndFlush(ret.get());
        }
        return ret.get();
    }
}
