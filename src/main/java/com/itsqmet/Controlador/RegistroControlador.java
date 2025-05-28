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
        model.addAttribute("usuario", new Registro() {
        });
        return "registro/registro";

    }

}
