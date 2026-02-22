package br.com.rian.workflow.service;

import br.com.rian.workflow.dto.ProjetoDTO;
import br.com.rian.workflow.dto.ProjetoResumoDTO;
import br.com.rian.workflow.dto.TarefaDTO;
import br.com.rian.workflow.model.Projeto;
import br.com.rian.workflow.model.Usuario;
import br.com.rian.workflow.repository.ProjetoRepository;
import br.com.rian.workflow.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProjetoService {

    private ProjetoRepository projetoRepository;
    private UsuarioRepository userRepository;

    public ProjetoService(ProjetoRepository projetoRepository,
                          UsuarioRepository userRepository) {
        this.projetoRepository = projetoRepository;
        this.userRepository = userRepository;
    }



    public ProjetoDTO create( Long idUser, ProjetoDTO projetoDTO){

        Usuario userEntity = userRepository.findById(idUser)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));


        Projeto projectEntity = Projeto.builder()
                .nome(projetoDTO.getNome())
                .descricao(projetoDTO.getDescricao())
                .dataCriacao(projetoDTO.getDataCriacao())
                .usuario(userEntity)
                .build();

        Projeto save = projetoRepository.save(projectEntity);

        return ProjetoDTO.builder()
                .id(save.getId())
                .nome(save.getNome())
                .descricao(save.getDescricao())
                .dataCriacao(save.getDataCriacao())
                .usuarioId(save.getUsuario().getId())
                .usuarioNome(save.getUsuario().getNome())
                .build();

    }

    @Transactional(readOnly = true)
    public List<ProjetoDTO> listAllByUsuario(Long usuarioId) {

        userRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado!"));

        List<Projeto> projetos = projetoRepository
                .findAllByUsuarioId(usuarioId);

        return projetos.stream()
                .map(entity -> ProjetoDTO.builder()
                        .id(entity.getId())
                        .nome(entity.getNome())
                        .descricao(entity.getDescricao())
                        .dataCriacao(entity.getDataCriacao())
                        .usuarioId(entity.getUsuario().getId())
                        .usuarioNome(entity.getUsuario().getNome())
                        .tarefas(
                                entity.getTarefas()
                                        .stream()
                                        .map(tarefa -> TarefaDTO.builder()
                                                .id(tarefa.getId())
                                                .titulo(tarefa.getTitulo())
                                                .descricao(tarefa.getDescricao())
                                                .prioridade(tarefa.getPrioridade())
                                                .status(tarefa.getStatus())
                                                .dataCriacao(tarefa.getDataCriacao())
                                                .projeto(
                                                        ProjetoResumoDTO.builder()
                                                                .id(entity.getId())
                                                                .nome(entity.getNome())
                                                                .build()
                                                )
                                                .build()
                                        )
                                        .toList()
                        )
                        .build()
                )
                .toList();
    }

    public ProjetoDTO findById(Long id){
        Projeto entity = projetoRepository.findById(id).orElseThrow(() -> new RuntimeException("Projeto não encontrado!"));

        return ProjetoDTO.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .descricao(entity.getDescricao())
                .dataCriacao(entity.getDataCriacao())
                .usuarioNome(entity.getUsuario().getNome())
                .build();

    }

    @Transactional(readOnly = true)
    public ProjetoDTO findByName(Long idUsuario, String name) {

        userRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Projeto projeto = projetoRepository
                .findByUsuarioIdAndNomeContainingIgnoreCase(idUsuario, name)
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado"));

        return ProjetoDTO.builder()
                .id(projeto.getId())
                .nome(projeto.getNome())
                .descricao(projeto.getDescricao())
                .dataCriacao(projeto.getDataCriacao())
                .usuarioId(projeto.getUsuario().getId())
                .usuarioNome(projeto.getUsuario().getNome())
                .build();
    }


    public ProjetoDTO updateProject(Long usuarioId, Long projetoId, ProjetoDTO dto){
        Projeto projeto = projetoRepository
                .findByIdAndUsuarioId(projetoId, usuarioId)
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado para este usuário"));
        if (dto.getNome() != null) {
            projeto.setNome(dto.getNome());
        }

        if (dto.getDescricao() != null) {
            projeto.setDescricao(dto.getDescricao());
        }

        Projeto atualizado = projetoRepository.save(projeto);

        return ProjetoDTO.builder()
                .id(atualizado.getId())
                .nome(atualizado.getNome())
                .descricao(atualizado.getDescricao())
                .dataCriacao(atualizado.getDataCriacao())
                .usuarioId(atualizado.getUsuario().getId())
                .usuarioNome(atualizado.getUsuario().getNome())
                .build();
    }


    @Transactional
    public ProjetoDTO delete(Long idUsuario, Long idProject){

        Projeto entity = projetoRepository
                .findByIdAndUsuarioId(idProject, idUsuario)
                .orElseThrow(() -> new RuntimeException("Projeto não encontrado para este usuário"));

        projetoRepository.delete(entity);

        return ProjetoDTO.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .descricao(entity.getDescricao())
                .dataCriacao(entity.getDataCriacao())
                .usuarioId(entity.getUsuario().getId())
                .usuarioNome(entity.getUsuario().getNome())
                .build();
    }

}
