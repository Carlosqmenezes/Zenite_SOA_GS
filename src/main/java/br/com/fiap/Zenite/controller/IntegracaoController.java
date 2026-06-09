package br.com.fiap.Zenite.controller;

import br.com.fiap.Zenite.service.NasaPowerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/integracao")
public class IntegracaoController {

    private final NasaPowerService nasaService;

    public IntegracaoController(
            NasaPowerService nasaService) {

        this.nasaService = nasaService;
    }

    @GetMapping
    public String consultarNasa() {

        return nasaService.buscarDadosClimaticos();
    }
}