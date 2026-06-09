package br.com.fiap.Zenite.repository;

import br.com.fiap.Zenite.entity.PropriedadeRural;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropriedadeRepository
        extends JpaRepository<PropriedadeRural, Long> {
}