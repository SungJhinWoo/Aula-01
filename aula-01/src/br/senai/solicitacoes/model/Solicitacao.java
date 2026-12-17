package br.senai.solicitacoes.model;

// Representa um pedido feito dentro da empresa.
public class Solicitacao {
    private int id;
    private String descricao;
    private StatusSolicitacao status;
    private Solicitante solicitante;
    private Setor setor;

    public Solicitacao(int id, String descricao, Solicitante solicitante, Setor setor) {
        this.id = id;
        this.descricao = descricao;
        this.solicitante = solicitante;
        this.setor = setor;
        this.status = StatusSolicitacao.ABERTA;
    }

    public int getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public StatusSolicitacao getStatus() {
        return status;
    }

    public Solicitante getSolicitante() {
        return solicitante;
    }

    public Setor getSetor() {
        return setor;
    }

    // Altera o andamento da solicitação.
    public void alterarStatus(StatusSolicitacao novoStatus) {
        this.status = novoStatus;
    }

    public void exibirDados() {
        System.out.println("Solicitação: " + id);
        System.out.println("Descrição: " + descricao);
        System.out.println("Solicitante: " + solicitante.getNome());
        System.out.println("Setor: " + setor.getNome());
        System.out.println("Status: " + status);
        System.out.println("------------------------------");
    }
}
