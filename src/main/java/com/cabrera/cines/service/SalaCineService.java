package com.cabrera.cines.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cabrera.cines.entities.SalaCine;
import com.cabrera.cines.exception.NotFoundException;
import com.cabrera.cines.repository.SalaRepository;

@Service
public class SalaCineService implements iSalaCineService{

    @Autowired
    private SalaRepository salaRepo;

    @Override
    public SalaCine salaPorId(Long id) {
        return salaRepo.findById(id)
                .orElseThrow(() -> new NotFoundException("La sala con ID " + id + " no existe"));
    }

    @Override
    public List<SalaCine> verSalas() {
        return salaRepo.findAll();
    }

    @Override
    public SalaCine guardarSala(SalaCine sala) {
        return salaRepo.save(sala);
    }

    @Override
    public SalaCine actualizarSala(Long id, SalaCine salaDatos) {
        SalaCine salaExistente = salaPorId(id); // Reusa el método que lanza excepción
        
        salaExistente.setNombre(salaDatos.getNombre());
        salaExistente.setEstado(salaDatos.getEstado());
        // No actualizamos 'activo' aquí, eso se maneja con el Delete
        
        return salaRepo.save(salaExistente);
    }

    @Override
    public void eliminarSala(Long id) {
        if (!salaRepo.existsById(id)) {
            throw new NotFoundException("No se puede eliminar, la sala no existe");
        }
        salaRepo.deleteById(id); // Esto dispara el @SQLDelete (borrado lógico)
    }
}
