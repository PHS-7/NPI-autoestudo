package com.autoestudo.backend.service;

import com.autoestudo.backend.exception.NotFoundException;
import com.autoestudo.backend.modelo.Curso;
import com.autoestudo.backend.repository.AlunoRepository;
import com.autoestudo.backend.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {
  private final CursoRepository repo;
  private final AlunoRepository alunoRepo;

  public CursoService(CursoRepository repo, AlunoRepository alunoRepo) {
    this.repo = repo; this.alunoRepo = alunoRepo;
  }

  public List<Curso> listar() { return repo.findAll(); }

  public Curso buscar(Long id) {
    return repo.findById(id).orElseThrow(() -> new NotFoundException("Curso não encontrado"));
  }

  public Curso salvar(Curso c) { return repo.save(c); }

  public Curso atualizar(Long id, Curso c) {
    Curso atual = buscar(id);
    atual.setNome(c.getNome());
    return repo.save(atual);
  }

  public void excluir(Long id) {
    if (alunoRepo.existsByCurso_Id(id)) {
      long qtd = alunoRepo.countByCurso_Id(id);
      throw new IllegalStateException("Curso possui " + qtd + " aluno(s) vinculado(s).");
    }
    repo.delete(buscar(id));
  }
}
