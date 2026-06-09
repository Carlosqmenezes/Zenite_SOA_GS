package br.com.fiap.Zenite.service;

import br.com.fiap.Zenite.entity.PropriedadeRural;
import br.com.fiap.Zenite.exception.ResourceNotFoundException;
import br.com.fiap.Zenite.repository.PropriedadeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropriedadeService {

    private final PropriedadeRepository repository;

    public PropriedadeService(PropriedadeRepository repository) {
        this.repository = repository;
    }

    public List<PropriedadeRural> listar() {
        return repository.findAll();
    }

    public PropriedadeRural buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Propriedade não encontrada: " + id));
    }

    public PropriedadeRural salvar(PropriedadeRural propriedade) {
        return repository.save(propriedade);
    }

    public PropriedadeRural atualizar(
            Long id,
            PropriedadeRural propriedade) {

        PropriedadeRural existente = buscarPorId(id);

        existente.setNome(propriedade.getNome());
        existente.setAreaHa(propriedade.getAreaHa());
        existente.setStatus(propriedade.getStatus());

        return repository.save(existente);
    }

    public void deletar(Long id) {

        buscarPorId(id);

        repository.deleteById(id);
    }
}