package br.com.ti.chamados.model;

/**
 * Enum que define os níveis de prioridade dos chamados.
 * Quanto menor o valor ordinal, maior a prioridade.
 */
public enum Prioridade {
    CRITICA(1, "Crítica"),
    ALTA(2, "Alta"),
    MEDIA(3, "Média"),
    BAIXA(4, "Baixa");

    private final int nivel;
    private final String descricao;

    Prioridade(int nivel, String descricao) {
        this.nivel = nivel;
        this.descricao = descricao;
    }

    public int getNivel() {
        return nivel;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
