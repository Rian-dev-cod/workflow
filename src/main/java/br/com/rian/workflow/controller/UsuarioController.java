package br.com.rian.workflow.controller;

import br.com.rian.workflow.dto.UsuarioDTO;
import br.com.rian.workflow.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<UsuarioDTO>> listAll() {
        return ResponseEntity.ok(usuarioService.listAll());
    }

    @PostMapping
    public ResponseEntity<UsuarioDTO> create(
            @Valid @RequestBody UsuarioDTO user) {

        return ResponseEntity.ok(
                usuarioService.create(user)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsuarioDTO> findById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                usuarioService.userByid(id)
        );
    }

    @GetMapping("/buscar")
    public ResponseEntity<UsuarioDTO> findByNome(
            @RequestParam String nome) {

        return ResponseEntity.ok(
                usuarioService.userByNome(nome)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<UsuarioDTO> update(
            @PathVariable Long id,
            @RequestBody UsuarioDTO user) {

        return ResponseEntity.ok(
                usuarioService.updateUsuario(id, user)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<UsuarioDTO> delete(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                usuarioService.deleteId(id)
        );
    }
}