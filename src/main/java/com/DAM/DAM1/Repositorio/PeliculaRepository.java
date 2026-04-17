package com.DAM.DAM1.Repositorio;

import com.DAM.DAM1.Dominio.Pelicula;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@AllArgsConstructor
public class PeliculaRepository {

    private List<Pelicula> peliculas = new ArrayList<>();

    public PeliculaRepository(){
        peliculas.add(new Pelicula(1L, "Pelicula1", "Categoria1", 2014));
        peliculas.add(new Pelicula(2L, "Pelicula2", "Categoria2", 2010));
        peliculas.add(new Pelicula(3L, "Pelicula3", "Categoria3", 2008));

    }

    public List<Pelicula>listarPeliculas(){
        return peliculas;
    }

    public Pelicula addPelicula(Pelicula pelicula){
        peliculas.add(pelicula);
        return pelicula;
    }

}
