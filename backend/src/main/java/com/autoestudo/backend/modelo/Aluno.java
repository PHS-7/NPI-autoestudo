package com.autoestudo.backend.modelo;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "alunos")
public class Aluno {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @NotBlank(message = "Nome do aluno é obrigatório")
  @Column(nullable = false)
  private String nome;

  @Email(message = "E-mail inválido")
  private String email;

  @NotNull(message = "Curso é obrigatório")
  @ManyToOne(fetch = FetchType.EAGER, optional = false)
  @JoinColumn(name = "curso_id", nullable = false)
  private Curso curso;
public Long getId() {
    return id;
}

public void setId(Long id) {
    this.id = id;
}

public String getNome() {
    return nome;
}

public void setNome(String nome) {
    this.nome = nome;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public Curso getCurso() {
    return curso;
}

public void setCurso(Curso curso) {
    this.curso = curso;
}
}
