package com.List.ToDo.dto;

import com.List.ToDo.Entity.Status;
import com.List.ToDo.Entity.Tarefa;
import jakarta.validation.constraints.NotBlank;
import org.springframework.scheduling.config.Task;

import java.time.LocalDate;

public class TarefaDTO {
    private long id;
    @NotBlank
    private String nome;
    @NotBlank
    private String descricao;
    private Status status;
    private LocalDate dtInicio;
    private LocalDate dtFim;

    public TarefaDTO() {}

    public TarefaDTO(Tarefa task) {
       this.nome = task.getNome();
       this.descricao = task.getDescricao();
       this.status = task.getStatus();
       this.dtInicio = task.getDtInicio();
       this.dtFim = task.getDtFim();
    }

    public TarefaDTO(String nome, String descricao, Status status, LocalDate dtInicio, LocalDate dtFim) {
        this.nome = nome;
        this.descricao = descricao;
        this.status = status;
        this.dtInicio = dtInicio;
        this.dtFim = dtFim;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getDtInicio() {
        return dtInicio;
    }

    public void setDtInicio(LocalDate dtInicio) {
        this.dtInicio = dtInicio;
    }

    public LocalDate getDtFim() {
        return dtFim;
    }

    public void setDtFim(LocalDate dtFim) {
        this.dtFim = dtFim;
    }
}
