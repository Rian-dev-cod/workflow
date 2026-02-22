package br.com.rian.workflow.dto;

import lombok.*;

import java.util.Date;
import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class ProjetoDTO {

    private Long id;
    private String nome;
    private String descricao;
    private Date dataCriacao;

    private Long usuarioId;
    private String usuarioNome;

    private List<TarefaDTO> tarefas;


}
