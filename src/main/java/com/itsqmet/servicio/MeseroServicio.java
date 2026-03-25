package com.itsqmet.servicio;

import com.itsqmet.entidad.Mesero;
import com.itsqmet.repositorio.MeseroRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MeseroServicio {

    @Autowired
    private MeseroRepositorio meseroRepositorio;

    //mostrar la lista de Productos
    public List<Mesero> mostrarMeseros(){
        return meseroRepositorio.findAll();
    }

    //buscar producto por codigo
    public Optional<Mesero> buscarMeseroPorId(Long id){
        return meseroRepositorio.findById(id);
    }

    //buscar Producto por nombre
    public List<Mesero> buscarMeseroPorNombre(String buscarMesero){
        if(buscarMesero==null||buscarMesero.isEmpty()){
            return meseroRepositorio.findAll();
        }else {
            return meseroRepositorio.findByNombreContainingIgnoreCase(buscarMesero);
        }
    }

    //guardar Producto
    public Mesero guardarMesero(Mesero mesero){
        return meseroRepositorio.save(mesero);
    }

    //eliminar Producto
    public void eliminarMesero(Long id){
        meseroRepositorio.deleteById(id);
    }
}