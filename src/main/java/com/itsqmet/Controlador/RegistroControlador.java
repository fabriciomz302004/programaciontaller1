package com.itsqmet.Controlador;

import com.itsqmet.Modelo.Registro;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.thymeleaf.model.IModel;


@Controller
public class RegistroControlador {
    @GetMapping("registro")
    public String pageRegistro(Model model) {
        model.addAttribute("empleado", new Registro() {
        });
        return "registro/registro";

    }




    @PostMapping("/enviarDatos")
    public String enviarDatos(@Valid @ModelAttribute("empleado") Registro usuario,
                              BindingResult result,
                              Model model) {

        if (result.hasErrors()) {
            return "Empleado/formularioRegistro";
        }

        model.addAttribute("nombre", usuario.getNombre());
        model.addAttribute("apellido", usuario.getApellido());
        model.addAttribute("ciudad", usuario.getCiudad());
        model.addAttribute("direccion", usuario.getDireccion());
        model.addAttribute("email", usuario.getEmail());
        model.addAttribute("postal", usuario.getPostal());
        model.addAttribute("password", usuario.getPassword());
        model.addAttribute("genero", usuario.getGenero());
        model.addAttribute("edad", usuario.getEdad());
        model.addAttribute("sueldo", usuario.getSueldo());

        return "Empleado/vistaFormulario";
    }
}
