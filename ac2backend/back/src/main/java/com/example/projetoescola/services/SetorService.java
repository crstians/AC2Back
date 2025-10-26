package com.example.projetoescola.services;

import com.example.projetoescola.models.Setor;
import com.example.projetoescola.repositories.SetorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SetorService {

    private final SetorRepository setorRepository;

    public SetorService(SetorRepository setorRepository) {
        this.setorRepository = setorRepository;
    }

    public Setor salvarSetor(Setor setor) {
        return setorRepository.save(setor);
    }

    public List<Setor> listarTodosSetores() {
        return setorRepository.findAll();
    }

    public Optional<Setor> buscarSetorPorId(Long id) {
        return setorRepository.findById(id);
    }

    public List<Setor> buscarPorNome(String nome) {
        return setorRepository.findByNome(nome);
    }

    public void deletarSetor(Long id) {
        setorRepository.deleteById(id);
    }
}
