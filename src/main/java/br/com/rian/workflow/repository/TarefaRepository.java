package br.com.rian.workflow.repository;

import br.com.rian.workflow.model.Projeto;
import br.com.rian.workflow.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {

    Optional<Tarefa> findByProjetoIdAndTituloContainingIgnoreCase(Long projetoId, String titulo);

    List<Tarefa> findAllByProjetoId(Long projetoId);

    Optional<Tarefa> findByIdAndProjetoId(Long tarefaId, Long projetoId);

}
