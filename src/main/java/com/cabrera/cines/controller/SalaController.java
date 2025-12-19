package com.cabrera.cines.controller;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.cabrera.cines.entities.SalaCine;
import com.cabrera.cines.service.iSalaCineService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/salas")
@Tag(name = "Salas de Cine", description = "Gestión de las salas")
public class SalaController {

    @Autowired
    private iSalaCineService salaServ;

    @GetMapping
    @Operation(summary = "Listar Salas", description = "Devuelve todas las salas activas")
    public ResponseEntity<List<SalaCine>> listarSalas() {
        return ResponseEntity.ok(salaServ.verSalas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar Sala", description = "Busca una sala por su ID")
    public ResponseEntity<SalaCine> obtenerSala(@PathVariable Long id) {
        return ResponseEntity.ok(salaServ.salaPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear Sala", description = "Guarda una nueva sala en la base de datos")
    public ResponseEntity<?> crearSala(@Valid @RequestBody SalaCine sala, BindingResult result) {
        if (result.hasErrors()) return validar(result);
        return ResponseEntity.ok(salaServ.guardarSala(sala));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar Sala", description = "Actualiza nombre o estado de una sala existente")
    public ResponseEntity<?> actualizarSala(@PathVariable Long id, @Valid @RequestBody SalaCine sala, BindingResult result) {
        if (result.hasErrors()) return validar(result);
        return ResponseEntity.ok(salaServ.actualizarSala(id, sala));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar Sala", description = "Realiza un borrado lógico de la sala")
    public ResponseEntity<Void> eliminarSala(@PathVariable Long id) {
        salaServ.eliminarSala(id);
        return ResponseEntity.noContent().build();
    }

    // Método auxiliar para validaciones
    private ResponseEntity<?> validar(BindingResult result) {
        Map<String, String> errores = new HashMap<>();
        result.getFieldErrors().forEach(err -> {
            errores.put(err.getField(), "El campo " + err.getField() + " " + err.getDefaultMessage());
        });
        return ResponseEntity.badRequest().body(errores);
    }
}