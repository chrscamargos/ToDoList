package com.biolab.todolist.DTO;

import com.biolab.todolist.entities.Tarefa;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioResponse {
    private long id;
    private String nome;
    private Tarefa tarefa;
}
