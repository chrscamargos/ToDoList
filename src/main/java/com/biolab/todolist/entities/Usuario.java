package com.biolab.todolist.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank
    private String nome;
    @OneToMany(cascade = CascadeType.ALL)
    private Tarefa tarefa;

    public Usuario(String nome, Tarefa tarefa) {
        this.nome = nome;
        this.tarefa = tarefa;
    }
}
