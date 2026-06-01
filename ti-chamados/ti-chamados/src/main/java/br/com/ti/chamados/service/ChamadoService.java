package br.com.ti.chamados.service;

import br.com.ti.chamados.model.Chamado;
import br.com.ti.chamados.model.Prioridade;
import br.com.ti.chamados.model.StatusChamado;
import br.com.ti.chamados.queue.PriorityLinkedQueue;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Serviço responsável por gerenciar os chamados de TI.
 * Utiliza a {@link PriorityLinkedQueue} para controle de ordem de atendimento.
 */
public class ChamadoService {

    private final PriorityLinkedQueue filaEspera;
    private final List<Chamado> historico;
    private Chamado chamadoEmAtendimento;

    public ChamadoService() {
        this.filaEspera = new PriorityLinkedQueue();
        this.historico = new ArrayList<>();
        this.chamadoEmAtendimento = null;
    }

    /**
     * Registra um novo chamado na fila de espera.
     */
    public Chamado registrarChamado(String titulo, String descricao, String solicitante, Prioridade prioridade) {
        Chamado chamado = new Chamado(titulo, descricao, solicitante, prioridade);
        filaEspera.enqueue(chamado);
        System.out.printf("%n✅ Chamado #%d registrado com sucesso! Prioridade: %s%n",
                chamado.getId(), prioridade.getDescricao());
        return chamado;
    }

    /**
     * Atende o próximo chamado da fila (o de maior prioridade e mais antigo).
     */
    public Chamado atenderProximo() {
        if (chamadoEmAtendimento != null) {
            System.out.println("\n⚠️  Já existe um chamado em atendimento: #" + chamadoEmAtendimento.getId());
            System.out.println("   Conclua ou cancele o chamado atual antes de prosseguir.");
            return null;
        }
        if (filaEspera.isEmpty()) {
            System.out.println("\n📭 Não há chamados na fila de espera.");
            return null;
        }
        chamadoEmAtendimento = filaEspera.dequeue();
        chamadoEmAtendimento.setStatus(StatusChamado.EM_ATENDIMENTO);
        System.out.println("\n🔧 Iniciando atendimento:");
        System.out.println(chamadoEmAtendimento);
        return chamadoEmAtendimento;
    }

    /**
     * Conclui o chamado que está em atendimento.
     */
    public void concluirAtendimento() {
        if (chamadoEmAtendimento == null) {
            System.out.println("\n⚠️  Nenhum chamado em atendimento no momento.");
            return;
        }
        chamadoEmAtendimento.setStatus(StatusChamado.CONCLUIDO);
        historico.add(chamadoEmAtendimento);
        System.out.printf("%n✔️  Chamado #%d concluído com sucesso!%n", chamadoEmAtendimento.getId());
        chamadoEmAtendimento = null;
    }

    /**
     * Cancela o chamado que está em atendimento.
     */
    public void cancelarAtendimento() {
        if (chamadoEmAtendimento == null) {
            System.out.println("\n⚠️  Nenhum chamado em atendimento no momento.");
            return;
        }
        chamadoEmAtendimento.setStatus(StatusChamado.CANCELADO);
        historico.add(chamadoEmAtendimento);
        System.out.printf("%n❌ Chamado #%d cancelado.%n", chamadoEmAtendimento.getId());
        chamadoEmAtendimento = null;
    }

    /**
     * Exibe todos os chamados na fila de espera.
     */
    public void exibirFila() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("              FILA DE CHAMADOS AGUARDANDO              ");
        System.out.println("═══════════════════════════════════════════════════════");

        if (filaEspera.isEmpty()) {
            System.out.println("  Nenhum chamado na fila.");
        } else {
            List<Chamado> chamados = filaEspera.listarTodos();
            for (int i = 0; i < chamados.size(); i++) {
                System.out.printf("  %d. %s%n", i + 1, chamados.get(i).toSummaryString());
            }
        }

        System.out.println("───────────────────────────────────────────────────────");

        for (Prioridade p : Prioridade.values()) {
            int qtd = filaEspera.sizeByPrioridade(p);
            if (qtd > 0) {
                System.out.printf("  Prioridade %-8s: %d chamado(s)%n", p.getDescricao(), qtd);
            }
        }

        System.out.printf("  TOTAL NA FILA      : %d chamado(s)%n", filaEspera.size());
        System.out.println("═══════════════════════════════════════════════════════");
    }

    /**
     * Exibe o histórico de chamados finalizados.
     */
    public void exibirHistorico() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("                 HISTÓRICO DE CHAMADOS                 ");
        System.out.println("═══════════════════════════════════════════════════════");
        if (historico.isEmpty()) {
            System.out.println("  Nenhum chamado finalizado ainda.");
        } else {
            for (Chamado c : historico) {
                System.out.printf("  %s%n", c.toSummaryString());
            }
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    /**
     * Exibe o chamado em atendimento no momento.
     */
    public void exibirEmAtendimento() {
        System.out.println("\n═══════════════════════════════════════════════════════");
        System.out.println("               CHAMADO EM ATENDIMENTO                  ");
        System.out.println("═══════════════════════════════════════════════════════");
        if (chamadoEmAtendimento == null) {
            System.out.println("  Nenhum chamado em atendimento.");
        } else {
            System.out.println(chamadoEmAtendimento);
        }
        System.out.println("═══════════════════════════════════════════════════════");
    }

    public Chamado getChamadoEmAtendimento() { return chamadoEmAtendimento; }
    public PriorityLinkedQueue getFilaEspera() { return filaEspera; }
    public List<Chamado> getHistorico() { return historico; }
}
