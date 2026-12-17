package br.senai.solicitacoes.model;

// Representa o setor que recebe ou acompanha a solicitação.
public class Setor {
    private String nome;

    public Setor(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
