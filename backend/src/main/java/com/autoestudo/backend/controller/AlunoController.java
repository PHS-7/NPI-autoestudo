package com.autoestudo.backend.controller;

import com.autoestudo.backend.DTO.AlunoRequest;
import com.autoestudo.backend.modelo.Aluno;
import com.autoestudo.backend.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/alunos")
@CrossOrigin
public class AlunoController {
  private final AlunoService service;
  public AlunoController(AlunoService service) { this.service = service; }

  @GetMapping public List<Aluno> listar() { return service.listar(); }

  @GetMapping("/{id}") public Aluno buscar(@PathVariable Long id) { return service.buscar(id); }

  @PostMapping
  public ResponseEntity<Aluno> criar(@RequestBody @Valid AlunoRequest req) {
    Aluno salvo = service.criar(req);
    return ResponseEntity.created(URI.create("/alunos/" + salvo.getId())).body(salvo);
  }

  @PutMapping("/{id}") public Aluno atualizar(@PathVariable Long id, @RequestBody @Valid AlunoRequest req) {
    return service.atualizar(id, req);
  }

  @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) {
    service.excluir(id);
    return ResponseEntity.noContent().build();
  }
}
