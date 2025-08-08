package com.examplo.tarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examplo.tarefas.entity.HistoricoTarefa;

public interface HistoricoTarefaRepository extends JpaRepository<HistoricoTarefa, Long> {
            
}
