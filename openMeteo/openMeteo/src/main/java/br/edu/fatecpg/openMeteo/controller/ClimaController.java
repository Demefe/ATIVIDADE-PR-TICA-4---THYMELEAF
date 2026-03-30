package br.edu.fatecpg.openMeteo.controller;

import br.edu.fatecpg.openMeteo.model.ClimaAtual;
import br.edu.fatecpg.openMeteo.service.ClimaDados;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ClimaController {
    private final ClimaDados climaDados;

    public ClimaController(ClimaDados climaDados) {
        this.climaDados = climaDados;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/buscar")
    public String buscarClima(@RequestParam String longitude, String latitude, Model model) {
        ClimaAtual resultado = climaDados.buscarClima(longitude, latitude);
        model.addAttribute("climaatual", resultado);
        return "resultado";
    }
}
