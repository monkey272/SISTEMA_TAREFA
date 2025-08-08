package com.examplo.tarefas.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examplo.tarefas.entity.Usuario;
import com.examplo.tarefas.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;




@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    
    public Optional<Usuario> buscarPorEmail(String email){
        return usuarioRepository.findByEmail(email);
    }
    public Usuario salvar (Usuario usuario){
        return usuarioRepository.save(usuario);
    }
    public Optional<Usuario> buscaPorId(Long Id){
        return usuarioRepository.findById(Id);
    }





}
