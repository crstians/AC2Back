package com.example.projetoescola.controllers;

import com.example.projetoescola.models.Funcionario;
import com.example.projetoescola.models.Projeto;
import com.example.projetoescola.repositories.FuncionarioRepository;
import com.example.projetoescola.repositories.ProjetoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@CrossOrigin
@RestController
@RequestMapping("/funcionarios")
public class FuncionarioController {

    private final FuncionarioRepository funcionarioRepository;
    private final ProjetoRepository projetoRepository;

    public FuncionarioController(FuncionarioRepository funcionarioRepository,
                                 ProjetoRepository projetoRepository) {
        this.funcionarioRepository = funcionarioRepository;
        this.projetoRepository = projetoRepository;
    }

    @PostMapping
    public ResponseEntity<Funcionario> criarFuncionario(@RequestBody Funcionario funcionario) {
        funcionario.setProjetos(buscarProjetosExistentes(funcionario.getProjetos()));
        Funcionario criado = funcionarioRepository.save(funcionario);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @GetMapping
    public ResponseEntity<List<Funcionario>> listarFuncionarios() {
        List<Funcionario> funcionarios = funcionarioRepository.findAll();
        return ResponseEntity.ok(funcionarios);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Funcionario> buscarFuncionarioPorId(@PathVariable Long id) {
        return funcionarioRepository.findById(id)
                .map(f -> ResponseEntity.ok(f))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Funcionario> atualizarFuncionario(@PathVariable Long id,
                                                            @RequestBody Funcionario funcionario) {
        Optional<Funcionario> existente = funcionarioRepository.findById(id);
        if (existente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Funcionario f = existente.get();
        f.setNome(funcionario.getNome());
        f.setProjetos(buscarProjetosExistentes(funcionario.getProjetos()));

        Funcionario atualizado = funcionarioRepository.save(f);
        return ResponseEntity.ok(atualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarFuncionario(@PathVariable Long id) {
        if (!funcionarioRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        funcionarioRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private List<Projeto> buscarProjetosExistentes(List<Projeto> projetos) {
        List<Projeto> projetosExistentes = new ArrayList<>();
        if (projetos != null) {
            for (Projeto p : projetos) {
                if (p.getId() != null) {
                    projetoRepository.findById(p.getId()).ifPresent(projetosExistentes::add);
                }
            }
        }
        return projetosExistentes;
    }
}
