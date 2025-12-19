package com.cabrera.cines.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.cabrera.cines.entities.Pelicula;

public interface PeliculaRepository extends JpaRepository<Pelicula, Long>{

    //Buscar producto por nombre
    Optional<Pelicula> findByNombre(String nombre);

    @Query(value = "SELECT obtener_pelicula_mas_larga()", nativeQuery = true)
    String llamarFuncionPeliculaMasLarga();
}
