package com.biolab.todolist.controllers;

import com.biolab.todolist.DTO.TarefaRequest;
import com.biolab.todolist.DTO.TarefaResponse;
import com.biolab.todolist.DTO.UsuarioRequest;
import com.biolab.todolist.DTO.UsuarioResponse;
import com.biolab.todolist.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("usuario")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity<?> criarUsuario(@RequestBody UsuarioRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.criarUsuario(req));
    }

    @GetMapping
    public ResponseEntity<List<UsuarioResponse>> mostrarUsuario(){
        return ResponseEntity.ok(usuarioService.mostrarUsuario());
    }
}
