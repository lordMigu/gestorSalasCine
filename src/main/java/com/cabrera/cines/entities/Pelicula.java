package com.cabrera.cines.entities;

import org.hibernate.annotations.*;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Entity
@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@SQLDelete(sql = "UPDATE pelicula SET activo = false WHERE id_pelicula = ?")
@SQLRestriction("activo = true")
public class Pelicula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPelicula;

    // @NotEmpty(message = "No puede estar vacío")
    @NotBlank(message = "No puede ser nulo ni string vacio")
    private String nombre;

    @NotNull(message = "La duración es obligatoria")
    @Min(value = 1, message = "La duración debe ser mayor a 0")
    private Integer duracion;

    @Column(name = "activo")
    private boolean activo = true;
}
