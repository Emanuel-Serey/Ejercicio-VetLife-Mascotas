package com.example.VetLife2.services;

import com.example.VetLife2.models.Mascota;
import com.example.VetLife2.models.MascotaDTO;
import com.example.VetLife2.repositories.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class MascotaService {
    @Autowired
    private MascotaRepository mascotaRepository;

    //Listar todas las mascotas
    public List<Mascota> getMascotas(){
        return mascotaRepository.obtenerMascota();
    }

    //Buscar por ID
    public Mascota getPorId(int id){
        return mascotaRepository.buscarPorID(id);
    }

    //Guardar Mascota
    public Mascota saveMascota(Mascota mascota){
        return mascotaRepository.guardarMascota(mascota);
    }

    //Actualizar Mascota
    public Mascota updateMascota(Mascota mascota){
        return mascotaRepository.actualizarMascota(mascota);
    }

    //Eliminar Mascota
    public void deleteMascota(int id){
        mascotaRepository.eliminarMascota(id);
    }

    //Total Mascotas
    public Map<String,Integer> getTotal(){
        Map<String,Integer> response = new HashMap<>();
        response.put("Cantidad de mascotas: ",mascotaRepository.obtenerMascota().size());
        return response;
    }

    //Filtrar por Especie
    public List<Map<String,String>> getByEspecie(String especie){
        List<Map<String,String>> response = new ArrayList<>();
        List<Mascota> mascotaList = mascotaRepository.buscarPorEspecie(especie);
        for(Mascota mascota : mascotaList){
            Map<String,String> mapMascota = new HashMap<>();
            mapMascota.put("nombre: ",mascota.getNombre());
            mapMascota.put("especie: ",mascota.getEspecie());
            mapMascota.put("nombre duenio: ",mascota.getNombreDuenio());
            mapMascota.put("estado salud: ",mascota.getEstadoSalud());
            response.add(mapMascota);
        }
        return response;
    }

    //Filtrar por especieDTO
    public List<MascotaDTO> getByEspecieDTO(String especie){
        List<MascotaDTO> response = new ArrayList<>();
        List<Mascota> mascotaList = mascotaRepository.buscarPorEspecie(especie);
        for(Mascota mascota : mascotaList){
            MascotaDTO mascotaDTO = new MascotaDTO(mascota.getNombre(),mascota.getEspecie(),mascota.getNombreDuenio(),mascota.getEstadoSalud());
            response.add(mascotaDTO);
        }
        return response;
    }




}
