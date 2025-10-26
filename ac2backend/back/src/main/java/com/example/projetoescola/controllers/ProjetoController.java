package com.example.projetoescola.controllers;

import com.example.projetoescola.models.Projeto;
import com.example.projetoescola.repositories.ProjetoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("/projetos")
public class ProjetoController {

    private final ProjetoRepository projetoRepository;

    public ProjetoController(ProjetoRepository projetoRepository) {
        this.projetoRepository = projetoRepository;
    }

    // Criar projeto
    @PostMapping
    public ResponseEntity<Projeto> criarProjeto(@RequestBody Projeto projeto) {
        Projeto criado = projetoRepository.save(projeto);
        return new ResponseEntity<>(criado, HttpStatus.CREATED);
    }

    // Listar todos os projetos
    @GetMapping
    public ResponseEntity<List<Projeto>> listarProjetos() {
        List<Projeto> projetos = projetoRepository.findAll();
        return new ResponseEntity<>(projetos, HttpStatus.OK);
    }

    // Buscar projeto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Projeto> buscarProjetoPorId(@PathVariable Long id) {
        Optional<Projeto> projeto = projetoRepository.findById(id);
        return projeto.map(p -> new ResponseEntity<>(p, HttpStatus.OK))
                      .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Atualizar projeto
    @PutMapping("/{id}")
    public ResponseEntity<Projeto> atualizarProjeto(@PathVariable Long id,
                                                    @RequestBody Projeto projeto) {
        Optional<Projeto> existente = projetoRepository.findById(id);
        if (existente.isPresent()) {
            Projeto p = existente.get();
            p.setNome(projeto.getNome());
            p.setDescricao(projeto.getDescricao());
            p.setDataInicio(projeto.getDataInicio());
            p.setDataFim(projeto.getDataFim());
            Projeto atualizado = projetoRepository.save(p);
            return new ResponseEntity<>(atualizado, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Deletar projeto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarProjeto(@PathVariable Long id) {
        if (projetoRepository.existsById(id)) {
            projetoRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    // Buscar por nome
    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<Projeto>> buscarPorNome(@PathVariable String nome) {
        List<Projeto> projetos = projetoRepository.findByNome(nome);
        return new ResponseEntity<>(projetos, HttpStatus.OK);
    }

    // Buscar por descrição
    @GetMapping("/descricao/{descricao}")
    public ResponseEntity<List<Projeto>> buscarPorDescricao(@PathVariable String descricao) {
        List<Projeto> projetos = projetoRepository.findByDescricao(descricao);
        return new ResponseEntity<>(projetos, HttpStatus.OK);
    }
}
