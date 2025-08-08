package com.examplo.tarefas.entity;

import java.util.List;

public enum Status {

    PENDENTE,
    ANDAMENTO,
    CONCLUIDO;

    public List<Tarefa> listarPorStatus() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
