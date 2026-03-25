package com.itsqmet.servicio;


import com.itsqmet.entidad.Plato;
import com.itsqmet.repositorio.PlatoRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PlatoServicio {

    @Autowired
    private PlatoRepositorio platoRepositorio;

    // Mostrar la lista de Platos
    public List<Plato> mostrarPlatos() {
        return platoRepositorio.findAll();
    }

    // Buscar plato por id
    public Optional<Plato> buscarPlatoPorId(Long id) {
        return platoRepositorio.findById(id);
    }

    // Buscar plato por nombre
    public List<Plato> buscarPlatoPorNombre(String buscarPlato){
        if(buscarPlato==null||buscarPlato.isEmpty()){
            return platoRepositorio.findAll();
        }else {
            return platoRepositorio.findByNombreContainingIgnoreCase(buscarPlato);
        }
    }

    // Guardar plato
    public Plato guardarPlato(Plato plato) {
        return platoRepositorio.save(plato);
    }

    // Eliminar plato
    public void eliminarPlato(Long id) {
        platoRepositorio.deleteById(id);
    }
}