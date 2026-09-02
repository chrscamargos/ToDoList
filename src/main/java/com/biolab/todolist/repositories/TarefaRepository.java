package com.biolab.todolist.repositories;

import com.biolab.todolist.entities.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository <Tarefa, Long>{
}
