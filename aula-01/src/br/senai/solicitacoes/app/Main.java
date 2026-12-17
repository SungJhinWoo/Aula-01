package br.senai.solicitacoes.app;

import br.senai.solicitacoes.model.Solicitante;
import br.senai.solicitacoes.model.Setor;
import br.senai.solicitacoes.model.Solicitacao;
import br.senai.solicitacoes.model.StatusSolicitacao;
import br.senai.solicitacoes.service.GerenciadorSolicitacao;

public class Main {
    public static void main(String[] args) {
        // Criando as pessoas e os setores.
        Solicitante solicitante1 = new Solicitante("Carlos Silva", "Manutenção");
        Solicitante solicitante2 = new Solicitante("Mariana Souza", "Produção");

        Setor setorTI = new Setor("Tecnologia da Informação");
        Setor setorManutencao = new Setor("Manutenção");

        // Criando duas solicitações.
        Solicitacao solicitacao1 = new Solicitacao(
                1, "Computador não está ligando", solicitante1, setorTI);

        Solicitacao solicitacao2 = new Solicitacao(
                2, "Manutenção de equipamento", solicitante2, setorManutencao);

        // Alterando os status, conforme a atividade guiada da apostila.
        solicitacao1.alterarStatus(StatusSolicitacao.EM_ATENDIMENTO);
        solicitacao2.alterarStatus(StatusSolicitacao.CONCLUIDA);

        // Registrando e mostrando as solicitações.
        GerenciadorSolicitacao gerenciador = new GerenciadorSolicitacao();
        gerenciador.registrarSolicitacao(solicitacao1);
        gerenciador.registrarSolicitacao(solicitacao2);
        gerenciador.listarSolicitacoes();
    }
}
