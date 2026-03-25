package com.itsqmet.Controlador;

import com.itsqmet.entidad.Mesero;
import com.itsqmet.servicio.MeseroServicio;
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
public class MeseroControlador {
    @Autowired
    private MeseroServicio meseroServicio;

    @GetMapping({"/meseros"})
    public String ListarMeseros(Model model) {
        model.addAttribute("meseros", this.meseroServicio.mostrarMeseros());
        return "pages/listaMeseros";
    }

    @GetMapping({"/formularioMeseros"})
    public String formularioMeseros(Model model) {
        model.addAttribute("meseros", new Mesero());
        return "pages/formularioMeseros";
    }

    @PostMapping({"/guardarMesero"})
    public String guardarMeseros(@Valid @ModelAttribute("mesero")  Mesero mesero,
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "pages/formularioMeseros";
        } else {
            this.meseroServicio.guardarMesero(mesero);
            return "redirect:/index";
        }
    }

    @GetMapping({"/editarMesero/{id}"})
    public String actualizarMesero(@PathVariable Long id, Model model) {
        Optional<Mesero> meseros = this.meseroServicio.buscarMeseroPorId(id);
        model.addAttribute("meseros", meseros);
        return "pages/formularioMeseros";
    }

    @GetMapping({"/eliminarMesero/{id}"})
    public String eliminarMesero(@PathVariable Long id) {
        this.meseroServicio.eliminarMesero(id);
        return "redirect:/meseros";
    }
}
