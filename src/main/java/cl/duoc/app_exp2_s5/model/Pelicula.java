package cl.duoc.app_exp2_s5.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "PELICULAS")
public class Pelicula {
    @Id
    @Column(name = "ID_PELICULA")
    private Long peliculaID;

    @Column(name = "TITULO")
    private String titulo;

    @Column(name = "ANIO")
    private Long anio;

    @Column(name = "DIRECTOR")
    private String director;

    @Column(name = "GENERO")
    private String genero;

    @Column(name = "SINOPSIS")
    private String sinopsis;

    @Column(name = "ISVALID")
    private Boolean isValid;

    public Long getPeliculaID() {
        return peliculaID;
    }

    public String getTitulo() {
        return titulo;
    }

    public Long getAnio() {
        return anio;
    }

    public String getDirector() {
        return director;
    }

    public String getGenero() {
        return genero;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public Boolean getIsValid() {
        return isValid;
    }

    public void setPeliculaID(Long peliculaID) {
        this.peliculaID = peliculaID;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAnio(Long anio) {
        this.anio = anio;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public void setIsValid(Boolean isValid) {
        this.isValid = isValid;
    }

    
}
