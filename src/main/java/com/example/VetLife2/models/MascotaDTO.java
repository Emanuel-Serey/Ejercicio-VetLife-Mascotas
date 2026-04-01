package com.example.VetLife2.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MascotaDTO {
    private String nombre;
    private String especie;
    private String nombreDuenio;
    private String estadoSalud;
}
