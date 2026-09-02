package com.biolab.todolist.DTO;

import com.biolab.todolist.entities.enums.Prioridade;
import com.biolab.todolist.entities.enums.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TarefaResponse {
    @Id
    private long id;
    private String nomeTarefa;
    private String descricao;
    private Prioridade prioridade;
    private Status status;
}
