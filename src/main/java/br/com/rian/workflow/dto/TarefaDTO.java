package br.com.rian.workflow.dto;

import br.com.rian.workflow.model.enums.Prioridade;
import br.com.rian.workflow.model.enums.Status;
import lombok.*;

import java.util.Date;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TarefaDTO {

    private Long id;
    private String titulo;
    private String descricao;
    private Prioridade prioridade;
    private Status status;
    private Date dataCriacao;
    private ProjetoResumoDTO projeto;
}
