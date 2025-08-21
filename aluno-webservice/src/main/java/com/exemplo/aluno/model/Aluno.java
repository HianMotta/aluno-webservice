package com.exemplo.aluno.model;

public class Aluno {
    private int idaluno;
    private String nome;
    private int idade;

    public Aluno() {}

    public Aluno(int idaluno, String nome, int idade) {
        this.idaluno = idaluno;
        this.nome = nome;
        this.idade = idade;
    }

    public int getIdaluno() { return idaluno; }
    public void setIdaluno(int idaluno) { this.idaluno = idaluno; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }
}
