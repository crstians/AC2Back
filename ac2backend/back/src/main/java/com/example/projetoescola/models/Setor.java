package com.example.projetoescola.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Setor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 200, nullable = false)
    private String nome;

    @JsonIgnore
    // Um setor pode ter muitos funcionários
    @OneToMany(mappedBy = "setor")
    @ToString.Exclude
    private List<Funcionario> funcionarios;
}
