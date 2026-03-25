package com.itsqmet.servicio;

import com.itsqmet.entidad.Mesa;
import com.itsqmet.repositorio.MesaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MesaServicio {

    @Autowired
    private MesaRepositorio mesaRepositorio;

    // Mostrar la lista de Mesas
    public List<Mesa> mostrarMesas() {
        return mesaRepositorio.findAll();
    }

    // Buscar mesa por id
    public Optional<Mesa> buscarMesaPorId(Long id) {
        return mesaRepositorio.findById(id);
    }



    // Guardar mesa
    public Mesa guardarMesa(Mesa mesa) {
        return mesaRepositorio.save(mesa);
    }

    // Eliminar mesa
    public void eliminarMesa(Long id) {
        mesaRepositorio.deleteById(id);
    }
}
