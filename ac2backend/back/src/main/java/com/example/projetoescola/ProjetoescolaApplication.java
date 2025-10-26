package com.example.projetoescola;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.projetoescola.models.Funcionario;
import com.example.projetoescola.models.Projeto;
import com.example.projetoescola.models.Setor;
import com.example.projetoescola.repositories.FuncionarioRepository;
import com.example.projetoescola.repositories.ProjetoRepository;
import com.example.projetoescola.repositories.SetorRepository;

@SpringBootApplication
public class ProjetoescolaApplication {

    @Bean
public CommandLineRunner init(
        @Autowired FuncionarioRepository funcionarioRepository,
        @Autowired ProjetoRepository projetoRepository,
        @Autowired SetorRepository setorRepository) {
    return args -> {

        // 1. Criar Setores e Projetos
        Setor setorTI = setorRepository.save(new Setor(null, "TI", null));
        Setor setorRH = setorRepository.save(new Setor(null, "RH", null));

        Projeto mindFlushFront = projetoRepository.save(Projeto.builder()
                .nome("MindFlush")
                .descricao("Desenvolvimento de funcionalidades(Buscar e Editar)")
                .build());

        Projeto mindFlushBack = projetoRepository.save(Projeto.builder()
                .nome("Portal RH")
                .descricao("Portal para gestão de funcionários")
                .build());

        // 2. Criar e Salvar cada Funcionário individualmente
        Funcionario paulo = Funcionario.builder().nome("Paulo").setor(setorTI).projetos(new ArrayList<>(List.of(mindFlushFront))).build();
        Funcionario luiz = Funcionario.builder().nome("Luiz").setor(setorTI).projetos(new ArrayList<>(List.of(mindFlushFront))).build();
        Funcionario matheus = Funcionario.builder().nome("Matheus").setor(setorTI).projetos(new ArrayList<>(List.of(mindFlushFront))).build();
        
        Funcionario cristian = Funcionario.builder().nome("Cristian").setor(setorTI).projetos(new ArrayList<>(List.of(mindFlushFront, mindFlushBack))).build();
        Funcionario giovanni = Funcionario.builder().nome("Giovanni").setor(setorTI).projetos(new ArrayList<>(List.of(mindFlushFront, mindFlushBack))).build();
        
        Funcionario amanda = Funcionario.builder().nome("Amanda").setor(setorRH).projetos(new ArrayList<>(List.of(mindFlushBack))).build();

        funcionarioRepository.saveAll(List.of(paulo, luiz, matheus, cristian, giovanni, amanda));
        
        System.out.println("--- DADOS INICIAIS CARREGADOS COM SUCESSO ---");
    };
}

    public static void main(String[] args) {
        SpringApplication.run(ProjetoescolaApplication.class, args);
    }
}
