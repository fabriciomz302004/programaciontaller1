package com.itsqmet.Controlador;

import com.itsqmet.entidad.Mesero;
import com.itsqmet.entidad.Usuario;
import com.itsqmet.servicio.UsuarioServicio;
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
public class UsuarioControlador {
    @Autowired
    private UsuarioServicio usuarioServicio;
    @GetMapping({"/usuario"})
    public String ListarUsuarios(Model model) {
        model.addAttribute("usuario", this.usuarioServicio.mostrarUsuarios());
        return "pages/listarUsuarios";
    }

    @GetMapping({"/formularioUsuarios"})
    public String formularioUsuarios(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "pages/formularioUsuarios";
    }

    @PostMapping({"/guardarUsuario"})
    public String guardarUsuario(@Valid @ModelAttribute("usuarios")  Usuario usuarios,
                                 BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "pages/formularioUsuario";
        } else {
            this.usuarioServicio.guardarUsuario(usuarios);
            return "redirect:/index";
        }
    }

    @GetMapping({"/eliminarUsuario/{id}"})
    public String eliminarUsuario(@PathVariable Long id) {
        this.usuarioServicio.eliminarUsuario(id);
        return "redirect:/usuarios";
    }
}
