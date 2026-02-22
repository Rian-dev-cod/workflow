package br.com.rian.workflow.service;

import br.com.rian.workflow.dto.ProjetoResumoDTO;
import br.com.rian.workflow.dto.TarefaDTO;
import br.com.rian.workflow.model.Projeto;
import br.com.rian.workflow.model.Tarefa;
import br.com.rian.workflow.repository.ProjetoRepository;
import br.com.rian.workflow.repository.TarefaRepository;
import org.springframework.data.annotation.Transient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TarefaService {

    private TarefaRepository tarefaRepository;
    private ProjetoRepository projectoRepository;


    public TarefaService(TarefaRepository tarefaRepository, ProjetoRepository projectoRepository) {
        this.tarefaRepository = tarefaRepository;
        this.projectoRepository = projectoRepository;
    }

    public TarefaDTO create(Long id, TarefaDTO tarefa){
        Projeto projeto =  projectoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada!"));


        Tarefa tarefaEntity = Tarefa.builder()
                .titulo(tarefa.getTitulo())
                .descricao(tarefa.getDescricao())
                .prioridade(tarefa.getPrioridade())
                .status(tarefa.getStatus())
                .dataCriacao(tarefa.getDataCriacao())
                .projeto(projeto)
                .build();

        Tarefa saved = tarefaRepository.save(tarefaEntity);

        return TarefaDTO.builder()
                .id(saved.getId())
                .titulo(saved.getTitulo())
                .descricao(saved.getDescricao())
                .prioridade(saved.getPrioridade())
                .status(saved.getStatus())
                .dataCriacao(saved.getDataCriacao())
                .projeto(ProjetoResumoDTO.builder()
                                .id(projeto.getId())
                                .nome(projeto.getNome())
                                .build()
                )
                .build();


    }

    @Transactional(readOnly = true)
    public List<TarefaDTO> listAllByProjeto(Long projetoId) {

        List<Tarefa> tarefas = tarefaRepository
                .findAllByProjetoId(projetoId);

        if (tarefas.isEmpty()) {
            throw new RuntimeException("Nenhuma tarefa encontrada para este projeto!");
        }

        return tarefas.stream()
                .map(entity -> TarefaDTO.builder()
                        .id(entity.getId())
                        .titulo(entity.getTitulo())
                        .descricao(entity.getDescricao())
                        .prioridade(entity.getPrioridade())
                        .status(entity.getStatus())
                        .dataCriacao(entity.getDataCriacao())
                        .projeto(
                                ProjetoResumoDTO.builder()
                                        .id(entity.getProjeto().getId())
                                        .nome(entity.getProjeto().getNome())
                                        .build()
                        )
                        .build()
                )
                .toList();
    }

    @Transactional(readOnly = true)
    public TarefaDTO findByID(Long tarefaId, Long projetoId){
        Tarefa entity = tarefaRepository
                .findByIdAndProjetoId(tarefaId, projetoId)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada!"));

        return TarefaDTO.builder()
                .id(entity.getId())
                .titulo(entity.getTitulo())
                .descricao(entity.getDescricao())
                .prioridade(entity.getPrioridade())
                .status(entity.getStatus())
                .dataCriacao(entity.getDataCriacao())
                .projeto(
                        ProjetoResumoDTO.builder()
                                .id(entity.getProjeto().getId())
                                .nome(entity.getProjeto().getNome())
                                .build()
                )
                .build();

    }

    @Transactional(readOnly = true)
    public TarefaDTO findByTitulo(Long projetoId, String titulo) {

        Tarefa entity = tarefaRepository
                .findByProjetoIdAndTituloContainingIgnoreCase(projetoId, titulo)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada!"));

        return TarefaDTO.builder()
                .id(entity.getId())
                .titulo(entity.getTitulo())
                .descricao(entity.getDescricao())
                .prioridade(entity.getPrioridade())
                .status(entity.getStatus())
                .dataCriacao(entity.getDataCriacao())
                .projeto(
                        ProjetoResumoDTO.builder()
                                .id(entity.getProjeto().getId())
                                .nome(entity.getProjeto().getNome())
                                .build()
                )
                .build();
    }


    @Transactional
    public TarefaDTO update(Long projetoId, Long tarefaId, TarefaDTO dto) {

        Tarefa tarefa = tarefaRepository
                .findByIdAndProjetoId(tarefaId, projetoId)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada para este projeto!"));

        if (dto.getTitulo() != null) {
            tarefa.setTitulo(dto.getTitulo());
        }

        if (dto.getDescricao() != null) {
            tarefa.setDescricao(dto.getDescricao());
        }

        if (dto.getPrioridade() != null) {
            tarefa.setPrioridade(dto.getPrioridade());
        }

        if (dto.getStatus() != null) {
            tarefa.setStatus(dto.getStatus());
        }

        Tarefa atualizado = tarefaRepository.save(tarefa);

        return TarefaDTO.builder()
                .id(atualizado.getId())
                .titulo(atualizado.getTitulo())
                .descricao(atualizado.getDescricao())
                .prioridade(atualizado.getPrioridade())
                .status(atualizado.getStatus())
                .dataCriacao(atualizado.getDataCriacao())
                .projeto(
                        ProjetoResumoDTO.builder()
                                .id(atualizado.getProjeto().getId())
                                .nome(atualizado.getProjeto().getNome())
                                .build()
                )
                .build();
    }


    @Transactional
    public void delete(Long projetoId, Long tarefaId) {

        Tarefa tarefa = tarefaRepository
                .findByIdAndProjetoId(tarefaId, projetoId)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada para este projeto!"));

        tarefaRepository.delete(tarefa);
    }


}
