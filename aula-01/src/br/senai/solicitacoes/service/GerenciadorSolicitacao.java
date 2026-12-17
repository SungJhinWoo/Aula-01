package br.senai.solicitacoes.service;

import br.senai.solicitacoes.model.Solicitacao;
import java.util.ArrayList;

// Guarda e apresenta as solicitações cadastradas.
public class GerenciadorSolicitacao {
    private ArrayList<Solicitacao> solicitacoes;

    public GerenciadorSolicitacao() {
        solicitacoes = new ArrayList<>();
    }

    public void registrarSolicitacao(Solicitacao solicitacao) {
        solicitacoes.add(solicitacao);
        System.out.println("Solicitação registrada com sucesso!");
    }

    public void listarSolicitacoes() {
        System.out.println("\n===== SOLICITAÇÕES CADASTRADAS =====");

        for (Solicitacao solicitacao : solicitacoes) {
            solicitacao.exibirDados();
        }
    }
}
