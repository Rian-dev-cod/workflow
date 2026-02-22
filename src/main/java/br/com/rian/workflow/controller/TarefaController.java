package br.com.rian.workflow.controller;

import br.com.rian.workflow.dto.TarefaDTO;
import br.com.rian.workflow.service.TarefaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefa")
public class TarefaController {

    private TarefaService tarefaService;

    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }


    @GetMapping("/{projetoId}/{tarefaId}")
    public ResponseEntity<TarefaDTO> findById(
            @PathVariable Long projetoId,
            @PathVariable Long tarefaId) {

        return ResponseEntity.ok(
                tarefaService.findByID(tarefaId, projetoId)
        );
    }

    @GetMapping("/projeto/{projetoId}")
    public ResponseEntity<List<TarefaDTO>> listAllByProjeto(
            @PathVariable Long projetoId) {

        return ResponseEntity.ok(tarefaService.listAllByProjeto(projetoId));
    }

    @GetMapping("/{projetoId}/buscar")
    public ResponseEntity<TarefaDTO> findByTitulo(
            @PathVariable Long projetoId,
            @RequestParam String titulo) {

        return ResponseEntity.ok(
                tarefaService.findByTitulo(projetoId, titulo)
        );
    }

    @PostMapping("/{id}")
    public ResponseEntity<TarefaDTO> create(
            @PathVariable Long id,
            @RequestBody TarefaDTO tarefa) {

        TarefaDTO tarefaDTO = tarefaService.create(id, tarefa);
        return ResponseEntity.ok(tarefaDTO);
    }


    @PutMapping("/{projetoId}/{tarefaId}")
    public ResponseEntity<TarefaDTO> update(
            @PathVariable Long projetoId,
            @PathVariable Long tarefaId,
            @RequestBody TarefaDTO dto) {

        return ResponseEntity.ok(
                tarefaService.update(projetoId, tarefaId, dto)
        );
    }


    @DeleteMapping("/{projetoId}/{tarefaId}")
    public ResponseEntity<Void> delete(
            @PathVariable Long projetoId,
            @PathVariable Long tarefaId) {

        tarefaService.delete(projetoId, tarefaId);
        return ResponseEntity.noContent().build();
    }


}
