package br.com.fiap.Zenite.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class NasaPowerService {

    public String buscarDadosClimaticos() {

        String url =
                "https://power.larc.nasa.gov/api/temporal/daily/point"
                        + "?parameters=T2M"
                        + "&community=RE"
                        + "&longitude=-46.63"
                        + "&latitude=-23.55"
                        + "&format=JSON"
                        + "&start=20250101"
                        + "&end=20250110";

        RestTemplate restTemplate =
                new RestTemplate();

        return restTemplate.getForObject(
                url,
                String.class
        );
    }
}