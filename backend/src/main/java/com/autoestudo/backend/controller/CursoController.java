package com.autoestudo.backend.controller;

import com.autoestudo.backend.modelo.Curso;
import com.autoestudo.backend.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/cursos")
@CrossOrigin // libere para o front local
public class CursoController {
  private final CursoService service;
  public CursoController(CursoService service) { this.service = service; }

  @GetMapping public List<Curso> listar() { return service.listar(); }

  @GetMapping("/{id}") public Curso buscar(@PathVariable Long id) { return service.buscar(id); }

  @PostMapping
  public ResponseEntity<Curso> criar(@RequestBody @Valid Curso curso) {
    Curso salvo = service.salvar(curso);
    return ResponseEntity.created(URI.create("/cursos/" + salvo.getId())).body(salvo);
  }

  @PutMapping("/{id}") public Curso atualizar(@PathVariable Long id, @RequestBody @Valid Curso curso) {
    return service.atualizar(id, curso);
  }

  @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) {
    service.excluir(id);
    return ResponseEntity.noContent().build();
  }
}
