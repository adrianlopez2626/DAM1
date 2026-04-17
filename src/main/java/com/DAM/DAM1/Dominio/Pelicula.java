package com.DAM.DAM1.Dominio;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity

public class Pelicula {
    @Id
    @GeneratedValue
    private Long id;
    private String titulo;
    private String genero;
    private int anio;
}
