package com.itsqmet.Controlador;

import com.itsqmet.entidad.Cliente;
import com.itsqmet.entidad.Mesa;
import com.itsqmet.entidad.Mesero;
import com.itsqmet.entidad.Plato;
import com.itsqmet.servicio.ClienteServicio;
import com.itsqmet.servicio.MesaServicio;
import com.itsqmet.servicio.MeseroServicio;
import com.itsqmet.servicio.PlatoServicio;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
@Controller
public class MesaControlador {


        @Autowired
        private MesaServicio mesaServicio;

    @Autowired
    private ClienteServicio clienteServicio;

    @Autowired
    private MeseroServicio meseroServicio;

    @Autowired
    private PlatoServicio platoServicio;


        @GetMapping({"/mesas"})
        public String ListarMesas(Model model) {
            model.addAttribute("mesas", this.mesaServicio.mostrarMesas());
            return "pages/listaMesas";
        }

        @GetMapping({"/formularioMesas"})
        public String formularioMesas(Model model) {
            model.addAttribute("mesa", new Mesa());
            List<Cliente> clientes = clienteServicio.mostrarClientes();
            model.addAttribute("clientes", clientes);
            List<Mesero> meseros = meseroServicio.mostrarMeseros();
            model.addAttribute("meseros", meseros);
            List<Plato> platos = platoServicio.mostrarPlatos();
            model.addAttribute("platos", platos);

            return "pages/formularioMesas";
        }

        @PostMapping({"/guardarMesa"})
        public String guardarMesa(@ModelAttribute("mesa") @Valid Mesa mesa, BindingResult result, Model model) {
            if (result.hasErrors()) {
                return "pages/formularioMesas";
            } else {
                this.mesaServicio.guardarMesa(mesa);
                return "redirect:/index";
            }
        }

        @GetMapping({"/editarMesa/{id}"})
        public String actualizarMesa(@PathVariable Long id, Model model) {
            Optional<Mesa> mesa = this.mesaServicio.buscarMesaPorId(id);
            model.addAttribute("mesa", mesa);
            return "pages/formularioMesas";
        }

        @GetMapping({"/eliminarMesa/{id}"})
        public String eliminarMesa(@PathVariable Long id) {
            this.mesaServicio.eliminarMesa(id);
            return "redirect:/mesas";
        }
    }


