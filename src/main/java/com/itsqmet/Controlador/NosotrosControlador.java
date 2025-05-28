package com.itsqmet.Controlador;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NosotrosControlador {
    @GetMapping("nosotros")
    public String pageNosotros() {
        return "nosotros/nosotros";

    }
}
