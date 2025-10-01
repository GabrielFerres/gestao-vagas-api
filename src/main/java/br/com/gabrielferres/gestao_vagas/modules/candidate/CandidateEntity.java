package br.com.gabrielferres.gestao_vagas.modules.candidate;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.validator.constraints.Length;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
@Entity(name = "candidate")
public class CandidateEntity {
  
  @Id
  @GeneratedValue(strategy = GenerationType.UUID)
  private UUID id;
  private String name;

  @NotBlank()
  @Pattern(regexp = "\\S+", message = "O nome não pode conter apenas espaços)")
  private String username;

  @Length(min = 8, max = 100, message = "A senha deve ter no mínimo 8 caracteres")
  private String password;

  @Email(message = "Email inválido")
  private String email;
  private String description;
  private String curriculum;

  @CreationTimestamp
  private LocalDateTime createdAt;

}
