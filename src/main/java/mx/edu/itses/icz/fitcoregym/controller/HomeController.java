package mx.edu.itses.icz.fitcoregym.controller;

import lombok.RequiredArgsConstructor;
import mx.edu.itses.icz.fitcoregym.service.PlanService;
import mx.edu.itses.icz.fitcoregym.service.RutinaService;
import mx.edu.itses.icz.fitcoregym.service.SocioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final PlanService planService;
    private final SocioService socioService;
    private final RutinaService rutinaService;

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("totalPlanes", planService.obtenerPlanesActivos().size());
        model.addAttribute("totalSocios", socioService.obtenerSociosActivos().size());
        model.addAttribute("totalRutinas", rutinaService.obtenerRutinasActivas().size());
        return "home/index";
    }
}