package com.example.projetoescola.repositories;

import com.example.projetoescola.models.Projeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjetoRepository extends JpaRepository<Projeto, Long> {
    List<Projeto> findByNome(String nome);
    List<Projeto> findByDescricao(String descricao);
}
