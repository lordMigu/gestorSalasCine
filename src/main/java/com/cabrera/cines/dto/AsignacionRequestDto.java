package com.cabrera.cines.dto;

import java.time.LocalDate;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AsignacionRequestDto {
    @NotNull(message = "El ID de la sala es obligatorio")
    private Long idSala;
    
    @NotNull(message = "El ID de la película es obligatorio")
    private Long idPelicula;
    
    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;
    
    @NotNull(message = "La fecha fin es obligatoria")
    private LocalDate fechaFin;
}