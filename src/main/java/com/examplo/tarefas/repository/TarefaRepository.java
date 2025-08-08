package com.examplo.tarefas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examplo.tarefas.entity.Tarefa;
import com.examplo.tarefas.entity.Usuario;

public interface TarefaRepository extends JpaRepository<Tarefa, Long > {
        List<Tarefa> findByStatus(com.examplo.tarefas.service.Status status);
        List<Tarefa> findByUsuario(Usuario usuario);


}
