package br.com.gabrielferres.gestao_vagas.exceptions;

public class UserFoundException extends RuntimeException {
  public UserFoundException() {
    super("Usuário já cadastrado");
  }
}