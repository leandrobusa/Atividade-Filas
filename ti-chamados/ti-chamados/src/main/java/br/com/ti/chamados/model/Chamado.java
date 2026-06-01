package br.com.ti.chamados.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Representa um chamado do departamento de TI.
 */
public class Chamado {

    private static final AtomicInteger CONTADOR = new AtomicInteger(1);
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final int id;
    private final String titulo;
    private final String descricao;
    private final String solicitante;
    private final Prioridade prioridade;
    private final LocalDateTime dataCriacao;
    private StatusChamado status;

    public Chamado(String titulo, String descricao, String solicitante, Prioridade prioridade) {
        this.id = CONTADOR.getAndIncrement();
        this.titulo = titulo;
        this.descricao = descricao;
        this.solicitante = solicitante;
        this.prioridade = prioridade;
        this.dataCriacao = LocalDateTime.now();
        this.status = StatusChamado.AGUARDANDO;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public String getSolicitante() { return solicitante; }
    public Prioridade getPrioridade() { return prioridade; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public StatusChamado getStatus() { return status; }

    public void setStatus(StatusChamado status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format(
                "┌─────────────────────────────────────────┐%n" +
                "│ Chamado #%-32d│%n" +
                "├─────────────────────────────────────────┤%n" +
                "│ Título    : %-29s│%n" +
                "│ Solicit.  : %-29s│%n" +
                "│ Prioridade: %-29s│%n" +
                "│ Status    : %-29s│%n" +
                "│ Criado em : %-29s│%n" +
                "└─────────────────────────────────────────┘",
                id,
                truncate(titulo, 29),
                truncate(solicitante, 29),
                prioridade.getDescricao(),
                status,
                dataCriacao.format(FORMATTER)
        );
    }

    public String toSummaryString() {
        return String.format("[#%03d] %-25s | Prioridade: %-8s | Status: %-10s | %s",
                id,
                truncate(titulo, 25),
                prioridade.getDescricao(),
                status,
                dataCriacao.format(FORMATTER));
    }

    private String truncate(String text, int maxLength) {
        if (text == null) return "";
        return text.length() > maxLength ? text.substring(0, maxLength - 3) + "..." : text;
    }
}
