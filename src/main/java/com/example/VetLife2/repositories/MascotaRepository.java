package com.example.VetLife2.repositories;

import com.example.VetLife2.exceptions.MascotaException;
import com.example.VetLife2.models.Mascota;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MascotaRepository {
    private List<Mascota> listaMascota = new ArrayList<>();

    //Listar las mascotas
    public List<Mascota> obtenerMascota(){
        return listaMascota;
    }

    public MascotaRepository(){
        listaMascota.add(new Mascota(1, "Firulais", "Perro", 5, "Juan", 20.2, "Saludable"));
        listaMascota.add(new Mascota(2, "Michi", "Gato", 3, "Ana", 5.6, "Saludable"));
        listaMascota.add(new Mascota(3, "Rocky", "Perro", 2, "Pedro", 18.4, "Enfermo"));
        listaMascota.add(new Mascota(4, "Luna", "Gato", 4, "Carla", 6.2, "Saludable"));
        listaMascota.add(new Mascota(5, "Max", "Perro", 6, "Luis", 25.3, "En tratamiento"));
        listaMascota.add(new Mascota(6, "Nemo", "Pez", 1, "Sofia", 1.7, "Saludable"));
        listaMascota.add(new Mascota(7, "Piolin", "Ave", 2, "Mario", 2.1, "Saludable"));
        listaMascota.add(new Mascota(8, "Simba", "Gato", 3, "Laura", 7.7, "Enfermo"));
    }

    //Buscar Por ID
    public Mascota buscarPorID(int id){
        for(Mascota mascota : listaMascota){
            if(mascota.getId()== id){
                return mascota;
            }
        }
        return null;
    }

    //Guardar Mascota
    public Mascota guardarMascota(Mascota masc){
        for(Mascota mascota : listaMascota){
            if(mascota.getId()==masc.getId()){
                throw new MascotaException("El id "+masc.getId()+" ya existe");
            }
        }
        listaMascota.add(masc);
        return masc;
    }

    //Actualizar Mascota
    public Mascota actualizarMascota(Mascota masc){
        for(int i = 0; i<listaMascota.size(); i++){
            if(listaMascota.get(i).getId()== masc.getId()){
                listaMascota.set(i,masc);
                return masc;
            }
        }
        throw new MascotaException("No existe la mascota");
    }

    //Eliminar Mascota
    public void eliminarMascota(int id){
        Mascota mascota = buscarPorID(id);
        listaMascota.remove(mascota);
    }

    //Filtrar por Especie
    public List<Mascota> buscarPorEspecie(String especie){
        List<Mascota> mascotaEspecie = new ArrayList<>();
        for(Mascota mascota : listaMascota){
            if(mascota.getEspecie().equals(especie)){
                mascotaEspecie.add(mascota);
            }
        }
        return mascotaEspecie;
    }
}
