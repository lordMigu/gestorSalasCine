package com.cabrera.cines.service;

import java.util.List;
import com.cabrera.cines.entities.SalaCine;

public interface iSalaCineService {
    SalaCine salaPorId(Long id);
    // Nuevos métodos
    List<SalaCine> verSalas();
    SalaCine guardarSala(SalaCine sala);
    SalaCine actualizarSala(Long id, SalaCine sala);
    void eliminarSala(Long id);
}