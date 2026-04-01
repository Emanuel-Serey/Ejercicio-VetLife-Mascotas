package com.example.VetLife2.models;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Mascota {
    @NotNull(message = "El campo ID es obligatorio")
    private Integer id;
    @NotNull(message = "El campo nombre es obligatorio")
    private String nombre;
    @NotNull(message = "El campo especie es obligatorio")
    private String especie;
    private Integer edad;
    @NotNull(message = "El campo nombre de dueño es obligatorio")
    private String nombreDuenio;
    private Double peso;
    @NotNull(message = "El campo estado de salud no puede estar vacio")
    private String estadoSalud;
}
