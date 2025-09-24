package com.autoestudo.backend.DTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AlunoRequest {
  @NotBlank(message = "Nome é obrigatório")
  public String nome;

  public String email;

  @NotNull(message = "cursoId é obrigatório")
  public Long cursoId;
}
 {
    
}
