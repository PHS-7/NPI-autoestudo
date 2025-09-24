package com.autoestudo.backend.service;

import com.autoestudo.backend.DTO.AlunoRequest;
import com.autoestudo.backend.exception.NotFoundException;
import com.autoestudo.backend.modelo.Aluno;
import com.autoestudo.backend.modelo.Curso;
import com.autoestudo.backend.repository.AlunoRepository;
import com.autoestudo.backend.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {
  private final AlunoRepository repo;
  private final CursoRepository cursoRepo;

  public AlunoService(AlunoRepository repo, CursoRepository cursoRepo) {
    this.repo = repo; this.cursoRepo = cursoRepo;
  }

  public List<Aluno> listar() { return repo.findAll(); }

  public Aluno buscar(Long id) {
    return repo.findById(id).orElseThrow(() -> new NotFoundException("Aluno não encontrado"));
  }

  public Aluno criar(AlunoRequest req) {
    Curso curso = cursoRepo.findById(req.cursoId)
      .orElseThrow(() -> new NotFoundException("Curso não encontrado"));
    Aluno a = new Aluno();
    a.setNome(req.nome);
    a.setEmail(req.email);
    a.setCurso(curso);
    return repo.save(a);
  }

  public Aluno atualizar(Long id, AlunoRequest req) {
    Aluno a = buscar(id);
    Curso curso = cursoRepo.findById(req.cursoId)
      .orElseThrow(() -> new NotFoundException("Curso não encontrado"));
    a.setNome(req.nome);
    a.setEmail(req.email);
    a.setCurso(curso);
    return repo.save(a);
  }

  public void excluir(Long id) { repo.delete(buscar(id)); }
}
