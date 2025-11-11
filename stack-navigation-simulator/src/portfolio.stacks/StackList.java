package portfolio.stacks;

import java.util.Iterator;
import java.util.NoSuchElementException;

/** Minimal singly linked list stack with iterator. */
public class StackList<Type> implements Iterable<Type> {
    private final String name;
    private Node<Type> top;
    private int size;

    public StackList(String name) {
        this.name = name;
        this.top = null;
        this.size = 0;
    }

    public void push(Type item) {
        Node<Type> n = new Node<>(item);
        n.next = top;
        top = n;
        size++;
    }

    public Type pop() {
        if (isEmpty()) return null;
        Type data = top.data;
        top = top.next;
        size--;
        return data;
    }

    public Type peek() { return isEmpty() ? null : top.data; }
    public void clear() { top = null; size = 0; }
    public boolean isEmpty() { return top == null; }
    public int size() { return size; }

    public String toString() {
        StringBuilder sb = new StringBuilder(name + " with " + size + " links:\n[");
        Node<Type> cur = top;
        while (cur != null) {
            sb.append(cur.data);
            if (cur.next != null) sb.append(", ");
            cur = cur.next;
        }
        sb.append("]");
        return sb.toString();
    }

    @Override public Iterator<Type> iterator() { return new StackIterator(); }

    private static class Node<E> {
        E data; Node<E> next;
        Node(E d) { data = d; }
    }

    private class StackIterator implements Iterator<Type> {
        private Node<Type> cur = top;
        public boolean hasNext() { return cur != null; }
        public Type next() {
            if (!hasNext()) throw new NoSuchElementException();
            Type d = cur.data; cur = cur.next; return d