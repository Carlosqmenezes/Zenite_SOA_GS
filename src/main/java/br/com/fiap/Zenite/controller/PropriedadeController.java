package br.com.fiap.Zenite.controller;

import br.com.fiap.Zenite.entity.PropriedadeRural;
import br.com.fiap.Zenite.service.PropriedadeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/propriedades")
public class PropriedadeController {

    private final PropriedadeService service;

    public PropriedadeController(PropriedadeService service) {
        this.service = service;
    }

    @GetMapping
    public List<PropriedadeRural> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public PropriedadeRural buscarPorId(
            @PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @PostMapping
    public PropriedadeRural salvar(
            @Valid @RequestBody PropriedadeRural propriedade) {

        return service.salvar(propriedade);
    }

    @PutMapping("/{id}")
    public PropriedadeRural atualizar(
            @PathVariable Long id,
            @RequestBody PropriedadeRural propriedade) {

        return service.atualizar(id, propriedade);
    }

    @DeleteMapping("/{id}")
    public void deletar(
            @PathVariable Long id) {

        service.deletar(id);
    }
}