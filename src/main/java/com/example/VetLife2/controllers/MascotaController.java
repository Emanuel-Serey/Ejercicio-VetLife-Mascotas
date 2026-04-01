package com.example.VetLife2.controllers;

import com.example.VetLife2.models.Mascota;
import com.example.VetLife2.models.MascotaDTO;
import com.example.VetLife2.services.MascotaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/mascotas")
@Validated
public class MascotaController {
    @Autowired
    private MascotaService mascotaService;

    //Listar Mascotas
    @GetMapping
    public ResponseEntity<List<Mascota>> listarMascotas(){
        return ResponseEntity.status(HttpStatus.OK).body(mascotaService.getMascotas());
    }

    //Buscar por ID
    @GetMapping("{id}")
    public ResponseEntity<Mascota> buscarPorId(@PathVariable int id){
        return ResponseEntity.status(HttpStatus.OK).body(mascotaService.getPorId(id));
    }

    //Registrar por ID
    @PostMapping
    public ResponseEntity<Mascota> agregarMascota(@Valid @RequestBody Mascota mascota){
        return ResponseEntity.status(HttpStatus.CREATED).body(mascotaService.saveMascota(mascota));
    }

    //Actualizar Mascota
    @PutMapping
    public ResponseEntity<Mascota> actualizarMascota(@Valid @RequestBody Mascota mascota){
        return ResponseEntity.status(HttpStatus.OK).body(mascotaService.updateMascota(mascota));
    }

    //Eliminar Mascota
    @DeleteMapping("{id}")
    public ResponseEntity<String> eliminarMascota(@PathVariable int id){
        mascotaService.deleteMascota(id);
        return ResponseEntity.ok("Mascota eliminada");
    }

    //Total Mascotas
    @GetMapping("/total")
    public ResponseEntity<Map<String,Integer>> totalMascotas(){
        return ResponseEntity.status(HttpStatus.OK).body(mascotaService.getTotal());
    }

    //Filtrar por especie
    @GetMapping("/especie/{especie}")
    public ResponseEntity<List<Map<String,String>>> buscarPorEspecie(@PathVariable String especie){
        return ResponseEntity.status(HttpStatus.OK).body(mascotaService.getByEspecie(especie));
    }

    //Filtrar por especieDTO
    @GetMapping("/especie/dto/{especie}")
    public ResponseEntity<List<MascotaDTO>> buscarPorEspecieDTO(@PathVariable String especie){
        return ResponseEntity.status(HttpStatus.OK).body(mascotaService.getByEspecieDTO(especie));
    }

}
