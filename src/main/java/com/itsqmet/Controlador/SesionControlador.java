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
        model.addAttribute("usuario", new Sesion() {
        });
        return "sesion/sesion";

    }

}
