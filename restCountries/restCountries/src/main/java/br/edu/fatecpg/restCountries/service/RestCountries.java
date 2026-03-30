package br.edu.fatecpg.restCountries.service;

import br.edu.fatecpg.restCountries.model.Pais;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

@Service
public class RestCountries {

    @Value("${rest-countries.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public Pais buscarPais(String nome) {
        String url = apiUrl+nome;

        Pais[] resposta = restTemplate.getForObject(url, Pais[].class);
        System.out.println("Resposta: " + resposta);

        if (resposta != null && resposta.length > 0) {
            return resposta[0];
        }

        return null;

    }
}



