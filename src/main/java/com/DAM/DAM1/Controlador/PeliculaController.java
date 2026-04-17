package com.DAM.DAM1.Controlador;


import com.DAM.DAM1.Dominio.Pelicula;
import com.DAM.DAM1.Servicio.PeliculaServicio;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    private final PeliculaServicio service;

    @GetMapping("/Lista")
    public List<Pelicula> obtenerTodas(){
        return service.obtenerTodas();
    }
    @PostMapping("/Guardar")
    public Pelicula guardar(@RequestBody Pelicula pelicula){
        return service.guardar(pelicula);
    }
}
