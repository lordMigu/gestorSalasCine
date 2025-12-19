package com.cabrera.cines.entities;

import org.hibernate.annotations.*;

import com.cabrera.cines.enums.Estado;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


// De requerirse eliminacion logica para salacine
@SQLDelete(sql = "UPDATE salacine SET activo = false WHERE id_sala = ?")
@SQLRestriction("activo = true")
@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
public class SalaCine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSala;
    private String nombre;
    
    @Enumerated(EnumType.STRING)
    private Estado estado;

    @Column(name = "activo")
    private boolean activo = true;
}
