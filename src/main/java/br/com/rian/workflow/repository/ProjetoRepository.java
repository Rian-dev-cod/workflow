package br.com.rian.workflow.repository;

import br.com.rian.workflow.model.Projeto;
import br.com.rian.workflow.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProjetoRepository extends JpaRepository<Projeto, Long> {

    List<Projeto> findAllByUsuarioId(Long usuarioId);

    Optional<Projeto> findByUsuarioIdAndNomeContainingIgnoreCase(Long usuarioId, String nome);

    Optional<Projeto> findByIdAndUsuarioId(Long projetoId, Long usuarioId);
}
