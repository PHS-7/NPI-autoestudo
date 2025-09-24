package com.autoestudo.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.autoestudo.backend.modelo.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
  boolean existsByNomeIgnoreCase(String nome);
}
