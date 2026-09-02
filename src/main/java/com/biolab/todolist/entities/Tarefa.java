package com.biolab.todolist.entities;

import com.biolab.todolist.entities.enums.Prioridade;
import com.biolab.todolist.entities.enums.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Tarefa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank
    private String nomeTarefa;
    private String descricao;
    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;
    @Enumerated(EnumType.STRING)
    private Status status;
    private Date dtEntrega;
    private LocalDateTime dtCriacao;
    @ManyToOne
    private Usuario usuario;

    public Tarefa(String nomeTarefa, String descricao, Prioridade prioridade, Status status, Date dtEntrega, LocalDateTime dtCriacao, Usuario usuario) {
        this.nomeTarefa = nomeTarefa;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.status = status;
        this.dtEntrega = dtEntrega;
        this.dtCriacao = dtCriacao;
        this.usuario = usuario;
    }
}
