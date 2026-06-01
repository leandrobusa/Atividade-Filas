package br.com.ti.chamados.queue;

/**
 * Interface genérica que define as operações fundamentais de uma fila (FIFO).
 *
 * @param <T> Tipo dos elementos armazenados na fila
 */
public interface Queue<T> {

    /**
     * Insere um elemento ao final da fila.
     * @param element Elemento a ser inserido
     */
    void enqueue(T element);

    /**
     * Remove e retorna o elemento do início da fila.
     * @return Elemento removido
     * @throws java.util.NoSuchElementException se a fila estiver vazia
     */
    T dequeue();

    /**
     * Retorna (sem remover) o elemento do início da fila.
     * @return Elemento do início da fila
     * @throws java.util.NoSuchElementException se a fila estiver vazia
     */
    T peek();

    /**
     * Verifica se a fila está vazia.
     * @return true se a fila não contém elementos
     */
    boolean isEmpty();

    /**
     * Retorna o número de elementos na fila.
     * @return Tamanho da fila
     */
    int size();

    /**
     * Remove todos os elementos da fila.
     */
    void clear();
}
