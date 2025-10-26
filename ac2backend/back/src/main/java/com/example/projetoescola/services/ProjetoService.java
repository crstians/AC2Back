package com.example.projetoescola.services;

import com.example.projetoescola.models.Projeto;
import com.example.projetoescola.repositories.ProjetoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProjetoService {

    private final ProjetoRepository projetoRepository;

    public ProjetoService(ProjetoRepository projetoRepository) {
        this.projetoRepository = projetoRepository;
    }

    // Salvar ou atualizar projeto
    public Projeto salvarProjeto(Projeto projeto) {
        return projetoRepository.save(projeto);
    }

    // Listar todos os projetos
    public List<Projeto> listarTodosProjetos() {
        return projetoRepository.findAll();
    }

    // Buscar projeto por ID
    public Optional<Projeto> buscarProjetoPorId(Long id) {  // <-- Long
        return projetoRepository.findById(id);
    }

    // Buscar projetos por descrição
    public List<Projeto> buscarPorDescricao(String descricao) {
        return projetoRepository.findByDescricao(descricao);
    }

    // Buscar projetos por nome
    public List<Projeto> buscarPorNome(String nome) {
        return projetoRepository.findByNome(nome);
    }

    // Deletar projeto por ID
    public void deletarProjeto(Long id) {  // <-- Long
        projetoRepository.deleteById(id);
    }
}
