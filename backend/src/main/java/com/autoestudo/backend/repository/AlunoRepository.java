package com.autoestudo.backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.autoestudo.backend.modelo.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
  boolean existsByCurso_Id(Long cursoId);
  long countByCurso_Id(Long cursoId);
}
