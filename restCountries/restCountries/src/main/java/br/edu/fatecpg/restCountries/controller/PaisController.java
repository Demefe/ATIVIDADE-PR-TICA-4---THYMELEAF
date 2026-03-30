package br.edu.fatecpg.restCountries.controller;

import br.edu.fatecpg.restCountries.model.Pais;
import br.edu.fatecpg.restCountries.service.RestCountries;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class PaisController {

    private final RestCountries restCountries;

    public PaisController(RestCountries restCountries) {
        this.restCountries = restCountries;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam String nome, Model model) {
        Pais resultado = restCountries.buscarPais(nome);
        model.addAttribute("pais", resultado);
        return "resultado";
    }
}
