package hard.task.three;

import java.util.Objects;

public class LinkedList<E> implements SimpleList<E> {
    private Node<E> head;
    private Node<E> tail;
    private int size;

    @Override
    public void add(E element) {
        Node<E> node = new Node<>(element);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
        size++;
    }

    @Override
    public E get(int index) {
        Objects.checkIndex(index, size);
        return nodeAt(index).value;
    }

    @Override
    public E remove(int index) {
        Objects.checkIndex(index, size);
        Node<E> removed;
        if (index == 0) {
            removed = head;
            head = head.next;
            if (head == null) {
                tail = null;
            }
        } else {
            Node<E> previous = nodeAt(index - 1);
            removed = previous.next;
            previous.next = removed.next;
            if (removed == tail) {
                tail = previous;
            }
        }
        size--;
        return removed.value;
    }

    @Override
    public int size() {
        return size;
    }

    private Node<E> nodeAt(int index) {
        Node<E> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    private static final class Node<E> {
        private final E value;
        private Node<E> next;

        private Node(E value) {
            this.value = value;
        }
    }
}
