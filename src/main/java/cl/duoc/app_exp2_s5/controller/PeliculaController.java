package cl.duoc.app_exp2_s5.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.app_exp2_s5.model.Pelicula;
import cl.duoc.app_exp2_s5.services.PeliculaService;

@RestController
@RequestMapping("/peliculas")
public class PeliculaController {
    
    @Autowired
    private PeliculaService peliculaService;

    @GetMapping
    public List<Pelicula> getPeliculas() {
        return peliculaService.getAllPeliculas();
    }

    @GetMapping("/{id}")
    public List<Pelicula> getPeliculasByID(@PathVariable Long id) {
        return peliculaService.getPeliculaByID(List.of(id));
    }

    @GetMapping("/create")
    public Pelicula createPelicula(@RequestBody Pelicula pelicula) {
        return peliculaService.createPelicula(pelicula);
    }

    @PutMapping("/modify")
    public Pelicula modifyPelicula(@RequestBody Pelicula pelicula) {
        return peliculaService.modifyPelicula(pelicula);
    }

    @DeleteMapping("/delete/{id}")
    public Pelicula deletePelicula(@PathVariable Long id) {
        return peliculaService.detelePelicula(id);
    }
}
