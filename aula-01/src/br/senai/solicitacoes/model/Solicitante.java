package br.senai.solicitacoes.model;

// Representa a pessoa que registra uma solicitação.
public class Solicitante {
    private String nome;
    private String setor;

    public Solicitante(String nome, String setor) {
        this.nome = nome;
        this.setor = setor;
    }

    public String getNome() {
        return nome;
    }

    public String getSetor() {
        return setor;
    }
}
