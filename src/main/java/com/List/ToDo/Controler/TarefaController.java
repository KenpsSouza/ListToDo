package com.List.ToDo.Controler;

import com.List.ToDo.Entity.Tarefa;
import com.List.ToDo.Service.TarefaService;
import com.List.ToDo.dto.TarefaDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tarefa")
public class TarefaController {

    @Autowired
    TarefaService tarefaService;

    @PostMapping("/criar")
    public ResponseEntity<?> criar(@Valid @RequestBody TarefaDTO dto){
        tarefaService.criarTarefa(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Tarefa criada com sucesso");
    }

    @PostMapping("/criar1")
    public ResponseEntity<?> criar1(@Valid @RequestBody TarefaDTO dto){
        tarefaService.criarTarefa(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Tarefa criada com sucesso");
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {

        tarefaService.deletarTarefa(id);

        return ResponseEntity.ok("Tarefa deletada com sucesso");
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {

        Tarefa tarefa = tarefaService.buscarTarefaPorId(id);

        if (tarefa == null) {
            return ResponseEntity.status(404).body("Tarefa não encontrada");
        }

        return ResponseEntity.ok(tarefa);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(
            @PathVariable Long id,
            @RequestBody TarefaDTO dto) {

        Tarefa tarefaAtualizada = tarefaService.atualizarTarefa(id, dto);

        if (tarefaAtualizada == null) {
            return ResponseEntity.status(404).body("Tarefa não encontrada");
        }

        return ResponseEntity.ok(tarefaAtualizada);
    }



}
