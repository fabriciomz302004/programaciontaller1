package com.itsqmet.Controlador;

import com.itsqmet.entidad.Cliente;
import com.itsqmet.entidad.Plato;
import com.itsqmet.servicio.ClienteServicio;
import com.itsqmet.servicio.PlatoServicio;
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
public class PlatoControlador {
    @Autowired
    private PlatoServicio platoServicio;

    //Leer datos
    //Leer
    @GetMapping("/platos")
    public String ListarPlatos(Model model){
        model.addAttribute("platos", this.platoServicio.mostrarPlatos());
        return "pages/listaPlatos";
    }

    //crear
    @GetMapping("/formularioPlatos")
    public String formularioPlatos(Model model) {
        model.addAttribute("platos", new Plato());
        return "pages/formularioPlatos";
    }

    @PostMapping("/guardarPlato")
    public String guardarPlato(@Valid @ModelAttribute("plato") Plato plato,
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "pages/formularioPlatos";
        }
        platoServicio.guardarPlato(plato);
        return "redirect:/index";
    }

    //actualizar Cliente
    @GetMapping("/editarPlato/{id}")
    public String actualizarPlato(@PathVariable Long id, Model model) {
        Optional<Plato> plato = platoServicio.buscarPlatoPorId(id);
        model.addAttribute("plato", plato);
        return "pages/formularioPlatos";
    }

    //eliminar Cliente
    @GetMapping("/eliminarPlato/{id}")
    public String eliminarPlato(@PathVariable Long id) {
        platoServicio.eliminarPlato(id);
        return "redirect:/platos";
    }

}
