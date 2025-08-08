package com.examplo.tarefas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.examplo.tarefas.entity.HistoricoTarefa;
import com.examplo.tarefas.entity.Tarefa;
import com.examplo.tarefas.entity.Usuario;
import com.examplo.tarefas.repository.HistoricoTarefaRepository;
import com.examplo.tarefas.repository.TarefaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefaRepository tarefaRepository;
    private final HistoricoTarefaRepository historicoTarefaRepository;

    public List<Tarefa> listarTodas(){
        return tarefaRepository.findAll();
    }
    public List<Tarefa> listaPorStatus(Status status){
        return tarefaRepository.findByStatus(status);
        
    }
    public Optional<Tarefa> buscarPorId(Long id){
        return tarefaRepository.findById(id);

    }

    public Tarefa salvar (Tarefa tarefa, Usuario usuario){
        Tarefa salva = tarefaRepository.save(tarefa);
        salvarHistorico("Criada tarefa: " + tarefa.getTitulo(), salva, usuario);
        return salva;
    }
     public Tarefa atualiza(Tarefa tarefa, Usuario usuario) {
        Tarefa atualizada = tarefaRepository.save(tarefa);
        salvarHistorico("Tarefa atualizada: " + tarefa.getTitulo(), atualizada, usuario);
        return atualizada;
    }
    
    public void deletar(Long id, Usuario usuario) {
        tarefaRepository.findById(id).ifPresent(tarefa -> {
            salvarHistorico("Tarefa deletada: " + tarefa.getTitulo(), tarefa, usuario);
            tarefaRepository.deleteById(id);
        });
    }

    private void salvarHistorico(String msg, Tarefa tarefa, Usuario usuario) {
        HistoricoTarefa h = new HistoricoTarefa();
        h.setAlteracao(msg);
        h.setTarefa(tarefa);
        h.setUsuario(usuario);
        historicoTarefaRepository.save(h);
    }

    public List<Tarefa> listarPorStatus(com.examplo.tarefas.entity.Status status) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
