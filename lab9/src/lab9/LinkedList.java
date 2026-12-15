package lab9;

public class LinkedList<E> implements List<E> {

    private class Node {
        E data;
        Node next;

        Node(E data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head = null;
    private int size = 0;

    private void checkIndex(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
    }

    private Node getNode(int i) {
        Node current = head;

        for (int k = 0; k < i; k++) {
            current = current.next;
        }

        return current;
    }

    public E get(int i) {
        checkIndex(i);
        return getNode(i).data;
    }

    public E set(int i, E e) {
        checkIndex(i);

        Node current = getNode(i);

        E old = current.data;
        current.data = e;

        return old;
    }

    public void add(int i, E e) {

        if (i < 0 || i > size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        Node newNode = new Node(e);

        if (i == 0) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = getNode(i - 1);

            newNode.next = current.next;
            current.next = newNode;
        }

        size++;
    }

    public E remove(int i) {
        checkIndex(i);

        Node removed;

        if (i == 0) {
            removed = head;
            head = head.next;
        } else {
            Node current = getNode(i - 1);

            removed = current.next;
            current.next = removed.next;
        }

        size--;

        return removed.data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void display() {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }
}
