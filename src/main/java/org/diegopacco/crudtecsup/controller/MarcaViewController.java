package org.diegopacco.crudtecsup.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador MVC para las vistas Thymeleaf.
 */
@Controller
public class MarcaViewController {

    @GetMapping({"/", "/marcas"})
    public String index() {
        return "marcas/index";
    }
}
