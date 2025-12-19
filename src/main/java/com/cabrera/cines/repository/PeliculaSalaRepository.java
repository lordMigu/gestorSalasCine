package com.cabrera.cines.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.cabrera.cines.entities.PeliculaSalaCine;

public interface PeliculaSalaRepository extends JpaRepository<PeliculaSalaCine, Long>{
    // Buscar película por nombre e ID de sala
    @Query("SELECT ps FROM PeliculaSalaCine ps WHERE ps.fkPelicula.nombre = :nombrePelicula AND ps.fkSalaCine.idSala = :idSala")
    Optional<PeliculaSalaCine> buscarPorNombrePeliculaYIdSala(@Param("nombrePelicula") String nombre, @Param("idSala") Long idSala);

    // Buscar por fecha (usamos fechaInicio como fecha_publicacion)
    List<PeliculaSalaCine> findByFechaInicio(LocalDate fecha);

    // Buscar por nombre de sala
    @Query("SELECT ps FROM PeliculaSalaCine ps WHERE ps.fkSalaCine.nombre = :nombreSala")
    List<PeliculaSalaCine> buscarPorNombreSala(@Param("nombreSala") String nombreSala);
}
