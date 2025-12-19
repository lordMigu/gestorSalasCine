package com.cabrera.cines.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cabrera.cines.dto.AsignacionRequestDto;
import com.cabrera.cines.entities.Pelicula;
import com.cabrera.cines.entities.PeliculaSalaCine;
import com.cabrera.cines.entities.SalaCine;
import com.cabrera.cines.exception.NotFoundException;
import com.cabrera.cines.repository.PeliculaRepository;
import com.cabrera.cines.repository.PeliculaSalaRepository;
import com.cabrera.cines.repository.SalaRepository;


@Service
public class PeliculaService implements iPeliculaService{

    @Autowired
    private PeliculaRepository peliRepo;

    @Autowired
    private PeliculaSalaRepository peliSalaRepo;

    @Autowired
    private SalaRepository salaRepo;

    @Override
    public Pelicula crearPelicula(Pelicula pelicula) {
        return peliRepo.save(pelicula);
    }

    @Override
    public List<Pelicula> verPeliculas() {
        return peliRepo.findAll();
    }
    
    // Pelicula segun el nombre
    @Override
    public Optional<Pelicula> verPeliNombre(String nombre) {
        return peliRepo.findByNombre(nombre);
    }
    

    @Override
    public Pelicula actualizarPelicula(Long id, Pelicula pelicula) {
        Pelicula peliporAct = peliRepo
            .findById(id)
            .orElseThrow(() -> new NotFoundException("Pelicula no encontrada"));
        
        peliporAct.setNombre(pelicula.getNombre());
        peliporAct.setDuracion(pelicula.getDuracion());

        return peliporAct;
    }

    @Override
    public void eliminarPelicula(Long id) {
        if (!peliRepo.existsById(id)) {
            throw new NotFoundException("Pelicula no encontrada para eliminar");
        }

        peliRepo.deleteById(id);
    }

    // Buscar la película de acuerdo con el nombre e identificador de sala
    @Override
    public PeliculaSalaCine buscarPeliculaEnSala(Long idSala, String nombrePelicula) {
        return peliSalaRepo.buscarPorNombrePeliculaYIdSala(nombrePelicula, idSala)
                .orElseThrow(() -> new NotFoundException("La película " + nombrePelicula + " no está asignada a la sala " + idSala));
    }

    // Presentar las películas y cantidad por fecha
    @Override
    public Map<String, Object> peliculasPorFecha(LocalDate fecha) {
        List<PeliculaSalaCine> asignaciones = peliSalaRepo.findByFechaInicio(fecha);
        
        // Extraer solo las películas de las asignaciones
        List<Pelicula> peliculas = asignaciones.stream()
                .map(PeliculaSalaCine::getFkPelicula)
                .collect(Collectors.toList());

        Map<String, Object> respuesta = new HashMap<>();
        respuesta.put("peliculas", peliculas);
        respuesta.put("cantidad", peliculas.size());
        
        return respuesta;
    }

    // Buscar por nombre de sala
    @Override
    public List<Pelicula> peliculasPorNombreSala(String nombreSala) {
        List<PeliculaSalaCine> asignaciones = peliSalaRepo.buscarPorNombreSala(nombreSala);

        if (asignaciones.isEmpty()) {
            throw new NotFoundException("La sala '" + nombreSala + "' no tiene películas asignadas");
        }

        return asignaciones.stream()
                .map(PeliculaSalaCine::getFkPelicula)
                .collect(Collectors.toList());
    }

    @Override
    public PeliculaSalaCine asignarPelicula(AsignacionRequestDto req) {
        // 1. Buscar la Película
        Pelicula pelicula = peliRepo.findById(req.getIdPelicula())
            .orElseThrow(() -> new NotFoundException("Película no encontrada"));

        // 2. Buscar la Sala
        SalaCine sala = salaRepo.findById(req.getIdSala())
            .orElseThrow(() -> new NotFoundException("Sala no encontrada"));

        // 3. Crear la relación
        PeliculaSalaCine asignacion = new PeliculaSalaCine();
        asignacion.setFkPelicula(pelicula);
        asignacion.setFkSalaCine(sala);
        asignacion.setFechaInicio(req.getFechaInicio());
        asignacion.setFechaFin(req.getFechaFin());

        // 4. Guardar en la tabla intermedia
        return peliSalaRepo.save(asignacion);
    }


}
