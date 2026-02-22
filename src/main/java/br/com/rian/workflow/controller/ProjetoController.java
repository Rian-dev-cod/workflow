package br.com.rian.workflow.controller;

import br.com.rian.workflow.dto.ProjetoDTO;
import br.com.rian.workflow.model.Projeto;
import br.com.rian.workflow.service.ProjetoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("Project")
public class ProjetoController {

    private ProjetoService projectService;


    public ProjetoController(ProjetoService projectService) {
        this.projectService = projectService;
    }


    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<ProjetoDTO>> listAllByUsuario(
            @PathVariable Long usuarioId) {

        return ResponseEntity.ok(
                projectService.listAllByUsuario(usuarioId)
        );
    }

    @PostMapping("/{id}")
    public ResponseEntity<ProjetoDTO> create(@PathVariable Long id,
                                             @RequestBody ProjetoDTO project){

        ProjetoDTO entity = projectService.create(id, project);
        return ResponseEntity.ok(entity);

    }

    @PutMapping("/{projetoId}/usuarios/{usuarioId}")
    public ResponseEntity<ProjetoDTO> update(
            @PathVariable Long usuarioId,
            @PathVariable Long projetoId,
            @RequestBody ProjetoDTO dto) {

        ProjetoDTO entity = projectService.updateProject(usuarioId, projetoId, dto);
        return ResponseEntity.ok(entity);
    }

    @DeleteMapping("/{projetoId}/usuario/{usuarioId}")
    public ResponseEntity<ProjetoDTO> delete( @PathVariable Long usuarioId,
                                              @PathVariable Long projetoId) {
        ProjetoDTO entity = projectService.delete(usuarioId, projetoId);
        return ResponseEntity.ok(entity);
    }

}
