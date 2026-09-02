package com.biolab.todolist.service;

import com.biolab.todolist.DTO.UsuarioRequest;
import com.biolab.todolist.DTO.UsuarioResponse;
import com.biolab.todolist.entities.Usuario;
import com.biolab.todolist.repositories.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public String criarUsuario(UsuarioRequest u){
        Usuario usuario = new Usuario();
        usuario.setNome(usuario.getNome());
        usuario.setTarefa(usuario.getTarefa());
        usuarioRepository.save(usuario);
        return "usuario criado com sucesso";
    }

    public List<UsuarioResponse> mostrarUsuario(){
        return usuarioRepository.findAll().stream().map(usuario -> new UsuarioResponse(usuario.getId(), usuario.getNome(), usuario.getTarefa())).toList();
    }


}
