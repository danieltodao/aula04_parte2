package com.biopark.alunos.model;

public class Aluno {

    private Long id;
    private String nome;
    private String email;
    private String curso;
    private String matricula;

    public Aluno() {
    }

    public Aluno(String nome, String email, String curso, String matricula) {
        this.nome = nome;
        this.email = email;
        this.curso = curso;
        this.matricula = matricula;
    }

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

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}