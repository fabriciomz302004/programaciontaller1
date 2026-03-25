package com.itsqmet.servicio;

import com.itsqmet.entidad.Cliente;
import com.itsqmet.repositorio.ClienteRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteServicio {

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    //mostrar la lista de clientes
    public List<Cliente> mostrarClientes(){
        return clienteRepositorio.findAll();
    }

    //buscar cliente por cedula
    public Optional<Cliente> buscarClientePorId(Long id){
        return clienteRepositorio.findById(id);
    }



    //guardar cliente
    public Cliente guardarCliente(Cliente cliente){
        return clienteRepositorio.save(cliente);
    }

    //eliminar Cliente
    public void eliminarCliente(Long id){
        clienteRepositorio.deleteById(id);
    }

}
