package br.com.ti.chamados.queue;

import br.com.ti.chamados.model.Chamado;
import br.com.ti.chamados.model.Prioridade;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Fila de chamados com suporte a prioridade, implementada
 * com múltiplas filas encadeadas — uma por nível de prioridade.
 *
 * <p><b>Regras:</b>
 * <ul>
 *   <li>Chamados são atendidos em ordem de prioridade (Crítica > Alta > Média > Baixa).</li>
 *   <li>Chamados com mesma prioridade seguem a ordem de criação (FIFO).</li>
 *   <li>NÃO utiliza PriorityQueue do Java. A estrutura interna é composta por
 *       {@link LinkedQueue} — uma para cada nível de prioridade.</li>
 * </ul>
 * </p>
 */
public class PriorityLinkedQueue {

    // Uma fila por nível de prioridade — indexada pelo ordinal do enum
    private final LinkedQueue<Chamado>[] filas;
    private int totalSize;

    @SuppressWarnings("unchecked")
    public PriorityLinkedQueue() {
        Prioridade[] prioridades = Prioridade.values();
        filas = new LinkedQueue[prioridades.length];
        for (int i = 0; i < prioridades.length; i++) {
            filas[i] = new LinkedQueue<>();
        }
        totalSize = 0;
    }

    /**
     * Enfileira um chamado na fila correspondente à sua prioridade. O(1)
     *
     * @param chamado Chamado a ser inserido
     */
    public void enqueue(Chamado chamado) {
        if (chamado == null) {
            throw new IllegalArgumentException("Chamado não pode ser nulo.");
        }
        int indice = chamado.getPrioridade().ordinal();
        filas[indice].enqueue(chamado);
        totalSize++;
    }

    /**
     * Remove e retorna o próximo chamado a ser atendido.
     * Segue a prioridade: Crítica → Alta → Média → Baixa.
     * Dentro da mesma prioridade, respeita a ordem de criação (FIFO). O(P) onde P = nº de prioridades
     *
     * @return Próximo chamado
     * @throws NoSuchElementException se não houver chamados na fila
     */
    public Chamado dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Não há chamados na fila.");
        }
        for (LinkedQueue<Chamado> fila : filas) {
            if (!fila.isEmpty()) {
                totalSize--;
                return fila.dequeue();
            }
        }
        throw new NoSuchElementException("Não há chamados na fila.");
    }

    /**
     * Retorna (sem remover) o próximo chamado a ser atendido. O(P)
     *
     * @return Próximo chamado
     * @throws NoSuchElementException se a fila estiver vazia
     */
    public Chamado peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Não há chamados na fila.");
        }
        for (LinkedQueue<Chamado> fila : filas) {
            if (!fila.isEmpty()) {
                return fila.peek();
            }
        }
        throw new NoSuchElementException("Não há chamados na fila.");
    }

    /**
     * Verifica se não há chamados na fila.
     */
    public boolean isEmpty() {
        return totalSize == 0;
    }

    /**
     * Retorna o número total de chamados aguardando.
     */
    public int size() {
        return totalSize;
    }

    /**
     * Retorna o número de chamados aguardando para uma prioridade específica.
     */
    public int sizeByPrioridade(Prioridade prioridade) {
        return filas[prioridade.ordinal()].size();
    }

    /**
     * Remove todos os chamados da fila.
     */
    public void clear() {
        for (LinkedQueue<Chamado> fila : filas) {
            fila.clear();
        }
        totalSize = 0;
    }

    /**
     * Retorna todos os chamados aguardando, ordenados por prioridade e ordem de criação.
     */
    public List<Chamado> listarTodos() {
        List<Chamado> todos = new ArrayList<>();
        for (LinkedQueue<Chamado> fila : filas) {
            todos.addAll(fila.toList());
        }
        return todos;
    }
}
