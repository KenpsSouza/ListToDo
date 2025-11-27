package com.List.ToDo.Repository;

import com.List.ToDo.Entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface TarefaRepository extends JpaRepository<Tarefa,Long> {

}
