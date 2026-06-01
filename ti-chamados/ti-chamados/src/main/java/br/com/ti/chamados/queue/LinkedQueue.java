package br.com.ti.chamados.queue;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Implementação de fila genérica utilizando lista encadeada simples.
 * Segue o princípio FIFO (First In, First Out).
 *
 * <p>Esta implementação NÃO utiliza PriorityQueue do Java.
 * A estrutura interna é uma lista encadeada com nós {@link Node}.</p>
 *
 * @param <T> Tipo dos elementos armazenados
 */
public class LinkedQueue<T> implements Queue<T> {

    private Node<T> head;  // Frente da fila (próximo a ser removido)
    private Node<T> tail;  // Final da fila (último inserido)
    private int size;

    public LinkedQueue() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    /**
     * Insere um elemento no final da fila. O(1)
     */
    @Override
    public void enqueue(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Elemento não pode ser nulo.");
        }
        Node<T> newNode = new Node<>(element);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.setNext(newNode);
            tail = newNode;
        }
        size++;
    }

    /**
     * Remove e retorna o elemento do início da fila. O(1)
     */
    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("A fila está vazia. Não há elementos para remover.");
        }
        T data = head.getData();
        head = head.getNext();
        if (head == null) {
            tail = null;
        }
        size--;
        return data;
    }

    /**
     * Retorna (sem remover) o elemento do início da fila. O(1)
     */
    @Override
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("A fila está vazia.");
        }
        return head.getData();
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    /**
     * Retorna todos os elementos da fila como lista (sem remover).
     */
    public List<T> toList() {
        List<T> list = new ArrayList<>();
        Node<T> current = head;
        while (current != null) {
            list.add(current.getData());
            current = current.getNext();
        }
        return list;
    }
}
