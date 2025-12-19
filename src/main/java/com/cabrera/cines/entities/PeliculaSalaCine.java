package com.cabrera.cines.entities;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class PeliculaSalaCine {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPeliculaSala;

    //Sala de Cine
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name="id_sala_cine")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private SalaCine fkSalaCine;

    //Pelicula
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name="id_pelicula")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Pelicula fkPelicula;

    private LocalDate fechaInicio;
    private LocalDate fechaFin;

}
