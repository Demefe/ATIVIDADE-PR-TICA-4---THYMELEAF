package br.edu.fatecpg.openMeteo.service;

import br.edu.fatecpg.openMeteo.model.ClimaAtual;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.ObjectMapper;

@Service
public class ClimaDados {

    @Value("${open-meteo.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ClimaAtual buscarClima(String longitude, String latitude) {
        String url = apiUrl + "?latitude=-" + longitude + "&longitude=-" + latitude + "&current=temperature_2m,windspeed_10m,weathercode&timezone=America/Sao_Paulo";

        ClimaAtual resposta = restTemplate.getForObject(url, ClimaAtual.class);
        System.out.println("Resposta: " + resposta);

        if (resposta != null) {
            return resposta;
        }

        return null;
    }
    }