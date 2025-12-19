package com.cabrera.cines.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.cabrera.cines.dto.AsignacionRequestDto;
import com.cabrera.cines.entities.Pelicula;
import com.cabrera.cines.entities.PeliculaSalaCine;

public interface iPeliculaService {
    Pelicula crearPelicula(Pelicula pelicula);
    List<Pelicula> verPeliculas();
    Optional<Pelicula> verPeliNombre(String nombre);
    Pelicula actualizarPelicula(Long id, Pelicula pelicula);
    void eliminarPelicula(Long id);
    
    PeliculaSalaCine buscarPeliculaEnSala(Long idSala, String nombrePelicula);    
    Map<String, Object> peliculasPorFecha(LocalDate fecha);    
    List<Pelicula> peliculasPorNombreSala(String nombreSala);
    PeliculaSalaCine asignarPelicula(AsignacionRequestDto request);
}
