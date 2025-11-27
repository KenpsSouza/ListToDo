package com.List.ToDo.Service;

import com.List.ToDo.Entity.Status;
import com.List.ToDo.Entity.Tarefa;
import com.List.ToDo.Repository.TarefaRepository;
import com.List.ToDo.dto.TarefaDTO;
import org.springframework.stereotype.Service;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public void criarTarefa(TarefaDTO dto) {
        Tarefa task = new Tarefa(dto);
        tarefaRepository.save(task);
    }


    public void deletarTarefa(Long id) {
        tarefaRepository.deleteById(id);
    }


    public Tarefa buscarTarefaPorId(Long id) {
        return tarefaRepository.findById(id).orElse(null);
    }


    public Tarefa atualizarTarefa(Long id, TarefaDTO dto) {

        Tarefa tarefa = tarefaRepository.findById(id).orElse(null);

        if (tarefa == null) {
            return null;
        }
        tarefa.setNome(dto.getNome());
        tarefa.setDescricao(dto.getDescricao());
        tarefa.setStatus(dto.getStatus());
        tarefa.setDtFim(dto.getDtFim());
        return tarefaRepository.save(tarefa);
    }





}
