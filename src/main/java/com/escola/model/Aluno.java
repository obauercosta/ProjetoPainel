package com.escola.model;

/**
 * Classe que representa um aluno no sistema, herdando características de Pessoa
 */
public class Aluno extends Pessoa {
    private String matricula;
    private Curso curso;

    public Aluno() {
        super();
    }

    public Aluno(int id, String nome, String cpf, String email, String matricula, Curso curso) {
        super(id, nome, cpf, email);
        this.matricula = matricula;
        this.curso = curso;
    }

    @Override
    public String exibirDados() {
        return "id = " + getId() +
                ", nome = " + getNome() +
                ", cpf = " + getCpf() + ", email = " + getEmail() +
                ", matricula = " + matricula +
                ", curso = " + (curso != null ? curso.getNome() : "Não matriculado");
    }

    // Getters e Setters
    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
}