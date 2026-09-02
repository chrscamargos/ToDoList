package com.biolab.todolist.controllers;

import com.biolab.todolist.DTO.TarefaRequest;
import com.biolab.todolist.DTO.TarefaResponse;
import com.biolab.todolist.service.TarefaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("tarefa")
public class TarefaController {
    private final TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @PostMapping
    public ResponseEntity<?> criarTarefa(@RequestBody TarefaRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefaService.criarTarefa(req));
    }

    @PutMapping


    @DeleteMapping("{id}")
    public ResponseEntity<?> deletarTarefa(@PathVariable long id){
        tarefaService.deletarTarefa(id);
        return ResponseEntity.ok("tarefa excluida com sucesso");
    }
}
