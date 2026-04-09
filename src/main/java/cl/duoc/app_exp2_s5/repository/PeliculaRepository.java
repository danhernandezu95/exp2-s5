package cl.duoc.app_exp2_s5.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import cl.duoc.app_exp2_s5.model.Pelicula;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long> {
    
}
