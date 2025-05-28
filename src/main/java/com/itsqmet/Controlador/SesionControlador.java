package com.itsqmet.Controlador;


import com.itsqmet.Modelo.Sesion;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class SesionControlador {
    @GetMapping("sesion")
    public String pageSesion(Model model) {
        model.addAttribute("empleado", new Sesion() {
        });
        return "sesion/sesion";

    }




    @PostMapping("/enviarDatosSesion")
    public String enviarDatos(@Valid @ModelAttribute("empleado") Sesion usuario,
                              BindingResult result,
                              Model model) {

        if (result.hasErrors()) {
            return "Empleado/formularioRegistro";
        }

        model.addAttribute("nombre", usuario.getNombre());
        model.addAttribute("email", usuario.getEmail());
        model.addAttribute("password", usuario.getPassword());
        model.addAttribute("genero", usuario.getGenero());
        model.addAttribute("sueldo", usuario.getSueldo());

        return "Empleado/vistaFormulario";
    }
}
