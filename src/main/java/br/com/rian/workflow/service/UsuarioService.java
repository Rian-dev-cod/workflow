package br.com.rian.workflow.service;

import br.com.rian.workflow.dto.ProjetoDTO;
import br.com.rian.workflow.dto.ProjetoResumoDTO;
import br.com.rian.workflow.dto.TarefaDTO;
import br.com.rian.workflow.dto.UsuarioDTO;
import br.com.rian.workflow.model.Usuario;
import br.com.rian.workflow.repository.UsuarioRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {


    private UsuarioRepository usuarioRepository;


    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }


    public UsuarioDTO create(UsuarioDTO user){

        if(user.getNome() == null || user.getNome().isBlank()){
            throw new RuntimeException("Nome é obrigatório");
        }

        if(user.getEmail() == null || user.getEmail().isBlank()){
            throw new RuntimeException("Email é obrigatório");
        }

        Usuario entity = Usuario.builder()
                .nome(user.getNome())
                .email(user.getEmail())
                .build();

        Usuario save = usuarioRepository.save(entity);

        return UsuarioDTO.builder()
                .id(save.getId())
                .nome(save.getNome())
                .email(save.getEmail())
                .projetos(null)
                .build();
    }

    @Transactional(readOnly = true)
    public UsuarioDTO userByNome(String nome){

        Usuario entity = usuarioRepository
                .findByNomeContainingIgnoreCase(nome)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        return UsuarioDTO.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .email(entity.getEmail())
                .projetos(
                        entity.getProjetos()
                                .stream()
                                .map(projeto -> ProjetoDTO.builder()
                                        .id(projeto.getId())
                                        .nome(projeto.getNome())
                                        .descricao(projeto.getDescricao())
                                        .dataCriacao(projeto.getDataCriacao())
                                        .usuarioId(entity.getId())
                                        .usuarioNome(entity.getNome())
                                        .tarefas(
                                                projeto.getTarefas()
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
                                                                                .id(projeto.getId())
                                                                                .nome(projeto.getNome())
                                                                                .build()
                                                                )
                                                                .build()
                                                        )
                                                        .toList()
                                        )
                                        .build()
                                )
                                .toList()
                )
                .build();
    }

    @Transactional(readOnly = true)
    public List<UsuarioDTO> listAll() {

        List<Usuario> usuarios = usuarioRepository.findAll();

        if (usuarios.isEmpty()) {
            throw new RuntimeException("Nenhum usuário encontrado!");
        }

        return usuarios.stream()
                .map(entity -> UsuarioDTO.builder()
                        .id(entity.getId())
                        .nome(entity.getNome())
                        .email(entity.getEmail())
                        .projetos(
                                entity.getProjetos()
                                        .stream()
                                        .map(projeto -> ProjetoDTO.builder()
                                                .id(projeto.getId())
                                                .nome(projeto.getNome())
                                                .descricao(projeto.getDescricao())
                                                .dataCriacao(projeto.getDataCriacao())
                                                .usuarioId(entity.getId())
                                                .usuarioNome(entity.getNome())
                                                .tarefas(
                                                        projeto.getTarefas()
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
                                                                                        .id(projeto.getId())
                                                                                        .nome(projeto.getNome())
                                                                                        .build()
                                                                        )
                                                                        .build()
                                                                )
                                                                .toList()
                                                )
                                                .build()
                                        )
                                        .toList()
                        )
                        .build()
                )
                .toList();
    }


    @Transactional(readOnly = true)
    public UsuarioDTO userByid(Long id) {

        Usuario entity = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario não encontrado"));

        return UsuarioDTO.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .email(entity.getEmail())
                .projetos(
                        entity.getProjetos()
                                .stream()
                                .map(projeto -> ProjetoDTO.builder()
                                        .id(projeto.getId())
                                        .nome(projeto.getNome())
                                        .descricao(projeto.getDescricao())
                                        .dataCriacao(projeto.getDataCriacao())
                                        .usuarioId(entity.getId())
                                        .usuarioNome(entity.getNome())
                                        .tarefas(
                                                projeto.getTarefas()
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
                                                                                .id(projeto.getId())
                                                                                .nome(projeto.getNome())
                                                                                .build()
                                                                )
                                                                .build()
                                                        )
                                                        .toList()
                                        )
                                        .build()
                                )
                                .toList()
                )
                .build();
    }


    public UsuarioDTO updateUsuario(Long id, UsuarioDTO user){

        Usuario usuarioEntity = usuarioRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuario não encontrado!")

        );

        Usuario atualizado = Usuario.builder()
                .id(usuarioEntity.getId())
                .nome(user.getNome() != null ? user.getNome() : usuarioEntity.getNome())
                .email(user.getEmail() != null ? user.getEmail() : usuarioEntity.getEmail())
                .build();

        Usuario saved = usuarioRepository.save(atualizado);

        return UsuarioDTO.builder()
                .id(saved.getId())
                .nome(saved.getNome())
                .email(saved.getEmail())
                .build();

    }

    public UsuarioDTO deleteId(Long id) {

        Usuario usuarioEntity = usuarioRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Usuario não encontrado!")

        );

        usuarioRepository.deleteById(id);

        return UsuarioDTO.builder()
                .id(usuarioEntity.getId())
                .nome(usuarioEntity.getNome())
                .email(usuarioEntity.getEmail())
                .build();

    }



}
