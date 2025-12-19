package com.cabrera.cines.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cabrera.cines.entities.SalaCine;

public interface SalaRepository extends JpaRepository<SalaCine, Long>{

}
