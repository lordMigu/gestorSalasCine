package com.cabrera.cines.controller;

import java.net.URI;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cabrera.cines.dto.AsignacionRequestDto;
import com.cabrera.cines.entities.Pelicula;
import com.cabrera.cines.entities.PeliculaSalaCine;
import com.cabrera.cines.exception.NotFoundException;
import com.cabrera.cines.repository.PeliculaRepository;
import com.cabrera.cines.service.iPeliculaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@Tag(name = "Peliculas", description = "Gestión de las peliculas")
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/peliculas")
public class PeliculaController {

    @Autowired
    private iPeliculaService peliServ;

    @Autowired
    private PeliculaRepository peliRepo;


    // Endpoints de extraccion
    @GetMapping()
    @Operation(summary = "Listar Películas", description = "Devuelve todas las peliculas activas")
    public ResponseEntity<List<Pelicula>> allPelis() {
        return ResponseEntity.ok(peliServ.verPeliculas());
    }

    // Ver pelicula con su nombre y el id de una sala
    @GetMapping("/sala/{id_sala}/nombre/{nombre}")
    @Operation(summary = "Películas por nombre y sala", description = "Ingresar nombre de pelicula y el id de sala")
    public ResponseEntity<?> peliDeSala(@PathVariable Long id_sala, @PathVariable String nombre) {
        PeliculaSalaCine peliSala = peliServ.buscarPeliculaEnSala(id_sala, nombre);
        // Devolvemos la pelicula encontrada (o el objeto asignacion si prefieres ver las fechas)
        return ResponseEntity.ok(peliSala.getFkPelicula());
    }

    // Películas por fecha y cantidad
    // Ejemplo de uso: /peliculas/fecha/2025-12-20
    @GetMapping("/fecha/{fecha}")
    @Operation(summary = "Películas por fecha", description = "Ingresar fecha de exhibicion")
    public ResponseEntity<?> peliculasPorFecha(@PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        return ResponseEntity.ok(peliServ.peliculasPorFecha(fecha));
    }

    // Películas por nombre de sala
    @GetMapping("/sala-nombre/{nombreSala}")
    @Operation(summary = "Películas por nombre de sala", description = "Ingresar fecha de exhibicion")
    public ResponseEntity<?> peliculasPorNombreSala(@PathVariable String nombreSala) {
        try {
            List<Pelicula> peliculas = peliServ.peliculasPorNombreSala(nombreSala);
            return ResponseEntity.ok(peliculas);
        } catch (NotFoundException e) {
            return ResponseEntity.ok("La sala '" + nombreSala + "' no tiene películas asignadas.");
        }
    }

    // Endpoint q usa una funcion en Postgresql
    @GetMapping("/mas-larga")
    @Operation(summary = "Película más larga", description = "Usa una función de PostgreSQL")
    public ResponseEntity<String> obtenerMasLarga() {
        return ResponseEntity.ok(peliRepo.llamarFuncionPeliculaMasLarga());
    }

    @PostMapping()
    @Operation(summary = "Crear película", description = "Crea tu película según los parámetros")
    public ResponseEntity<?> crearPeli(
        @Valid @RequestBody Pelicula pelicula, 
        BindingResult result
    ) {
        if (result.hasFieldErrors()) {
            return validation(result);
        }

        Pelicula creada = peliServ.crearPelicula(pelicula);

        return ResponseEntity.created(URI.create("/peliculas" + creada.getIdPelicula())).body(creada);
    }
    
    @PutMapping("{id}")
    @Operation(summary = "Actualiza película", description = "Actualiza tu película")
    public ResponseEntity<?> putMethodName(
        @Valid @PathVariable Long id,
        @RequestBody Pelicula pelicula, 
        BindingResult result
    ) {
        if (result.hasFieldErrors()) {
            return validation(result);
        }        
        return ResponseEntity.ok(peliServ.actualizarPelicula(id, pelicula));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Borrar película", description = "Ingresar el id")
    public ResponseEntity<Void> borrarPelicula (@PathVariable Long id) {
        peliServ.eliminarPelicula(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/asignar")
    @Operation(summary = "Asignar Película a Sala", description = "Crea una relación entre una película y una sala con fechas")
    public ResponseEntity<?> asignarPeliculaASala(@Valid @RequestBody AsignacionRequestDto request, BindingResult result) {
        if (result.hasErrors()) {
            return validation(result); // Reutiliza tu método de validación existente
        }
        
        PeliculaSalaCine nuevaAsignacion = peliServ.asignarPelicula(request);
        return ResponseEntity.ok(nuevaAsignacion);
    }

    private ResponseEntity<?> validation(BindingResult result) {
        Map<String, String> errors = new HashMap<>();

        result.getFieldErrors().forEach(err -> {
            errors.put(err.getField(), "Error en el campo " + err.getField() + ": " + err.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errors);
    }

    
}
