package com.cabrera.cines.service;

import java.util.Optional;

import com.cabrera.cines.entities.PeliculaSalaCine;

public interface iPeliculaSalaCineService {
    Optional<PeliculaSalaCine> traerPeliculaSalaCine(Long id);
}
