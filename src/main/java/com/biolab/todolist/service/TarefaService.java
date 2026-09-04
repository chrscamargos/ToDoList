package com.biolab.todolist.service;

import com.biolab.todolist.DTO.TarefaRequest;
import com.biolab.todolist.DTO.TarefaResponse;
import com.biolab.todolist.DTO.UsuarioResponse;
import com.biolab.todolist.entities.Tarefa;
import com.biolab.todolist.entities.Usuario;
import com.biolab.todolist.entities.enums.Status;
import com.biolab.todolist.repositories.TarefaRepository;
import com.biolab.todolist.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TarefaService {
    private final TarefaRepository tarefaRepository;
    private final UsuarioRepository usuarioRepository;

    public TarefaService(TarefaRepository tarefaRepository, UsuarioRepository usuarioRepository) {
        this.tarefaRepository = tarefaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public String criarTarefa(TarefaRequest t){
        Usuario usuario = usuarioRepository.findById(t.getIdUsuario()).orElseThrow();
        Tarefa tarefa = new Tarefa();
        tarefa.setUsuario(usuario);
        tarefa.setNomeTarefa(t.getNomeTarefa());
        tarefa.setDescricao(t.getDescricao());
        tarefa.setPrioridade(t.getPrioridade());
        tarefa.setDtEntrega(t.getDtEntrega());
        tarefa.setDtCriacao(LocalDateTime.now());
        tarefa.setStatus(Status.PENDENTE);
        tarefaRepository.save(tarefa);
        return "tarefa adicionada";
    }

    public String deletarTarefa(long id){
        Tarefa tarefa = tarefaRepository.findById(id).orElseThrow();
        tarefaRepository.deleteById(id);
        return "tarefa excluida com sucesso";
    }

    public String editarTarefa(long id, TarefaRequest request){
        Tarefa alterarTarefa = tarefaRepository.findById(id).orElseThrow();
        alterarTarefa.setNomeTarefa(request.getNomeTarefa());
        alterarTarefa.setDescricao(request.getDescricao());
        alterarTarefa.setStatus(request.getStatus());
        alterarTarefa.setPrioridade(request.getPrioridade());
        alterarTarefa.setDtEntrega(request.getDtEntrega());
        tarefaRepository.save(alterarTarefa);
        return "tarefa editada com sucesso";
    }

    public List<TarefaResponse> mostrarTarefa(){
        return tarefaRepository.findAll().stream().map(tarefa -> new TarefaResponse(tarefa.getId(), tarefa.getNomeTarefa(), tarefa.getDescricao(), tarefa.getPrioridade(), tarefa.getStatus())).toList();
    }


}
