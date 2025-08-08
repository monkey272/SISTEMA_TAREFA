package com.examplo.tarefas.controller;


import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examplo.tarefas.entity.Status;
import com.examplo.tarefas.entity.Tarefa;
import com.examplo.tarefas.entity.Usuario;
import com.examplo.tarefas.service.TarefaService;
import com.examplo.tarefas.service.UsuarioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/tarefas")
@RequiredArgsConstructor
public class TarefaController {

    private final TarefaService tarefaService;
    private final UsuarioService usuarioService;

    @GetMapping //ele vai apenas listar la do banco TODOS 
    public List<Tarefa> listar() {
        return tarefaService.listarTodas();
    }

    @GetMapping("/status/{status}") // vai dar o comando de listar apenas os status de cada tarefa 
    public List<Tarefa> porStatus(@PathVariable Status status) {
        return status.listarPorStatus();
    }

    @PostMapping("/tarefas")
    public ResponseEntity<Tarefa> criar(@RequestBody Tarefa tarefa, Principal principal) {
        Usuario usuario = usuarioService.buscarPorEmail(principal.getName()).orElseThrow();
        tarefa.setUsuario(usuario);
        return ResponseEntity.ok(tarefaService.salvar(tarefa, usuario));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @RequestBody Tarefa tarefa, Principal principal) {
        Usuario usuario = usuarioService.buscarPorEmail(principal.getName()).orElseThrow();
        tarefa.setId(id);
        tarefa.setUsuario(usuario);
        return ResponseEntity.ok(tarefaService.atualiza(tarefa, usuario));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id, Principal principal) {
        Usuario usuario = usuarioService.buscarPorEmail(principal.getName()).orElseThrow();
        tarefaService.deletar(id, usuario);
        return ResponseEntity.noContent().build();
    }
}
