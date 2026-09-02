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
public class TarefaRequest {
    @NotBlank
    private String nomeTarefa;
    private String descricao;
    @Enumerated(EnumType.STRING)
    private Prioridade prioridade;
    @Enumerated(EnumType.STRING)
    private Date dtEntrega;
    private Status status;
    private long idUsuario;
}
