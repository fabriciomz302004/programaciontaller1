package com.itsqmet.Controlador;


import com.itsqmet.entidad.Cliente;
import com.itsqmet.servicio.ClienteServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Optional;


@Controller
public class ClienteControlador {

    @Autowired
    private ClienteServicio clienteServicio;

    //Leer datos
    //Leer
    @GetMapping("/clientes")
    public String ListarClientes(Model model){
        model.addAttribute("clientes", clienteServicio.mostrarClientes());
        return "pages/listaClientes";
    }

    //crear
    @GetMapping("/formularioCliente")
    public String formularioCliente(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "pages/formularioClientes";
    }

    @PostMapping("/guardarCliente")
    public String guardarCliente(@Valid @ModelAttribute("cliente") Cliente cliente,
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "pages/formularioClientes";
        }
        clienteServicio.guardarCliente(cliente);
        return "redirect:/index";
    }

    //actualizar Cliente
    @GetMapping("/editarCliente/{id}")
    public String actualizarCliente(@PathVariable Long id, Model model) {
        Optional<Cliente> cliente = clienteServicio.buscarClientePorId(id);
        model.addAttribute("cliente", cliente);
        return "pages/formularioClientes";
    }

    //eliminar Cliente
    @GetMapping("/eliminarCliente/{id}")
    public String eliminarCliente(@PathVariable Long id) {
        clienteServicio.eliminarCliente(id);
        return "redirect:/clientes";
    }


}
