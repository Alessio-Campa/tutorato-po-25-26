package it.unive.dais.po.tutorato.tinyjdk;

import java.util.function.Function;
import java.util.Scanner;

interface Iterator<T> {
    boolean hasNext();
    T next();
}

interface Iterable<T> {
    Iterator<T> iterator();
}

class Node<T> {
    private T data;
    private Node<T> next;

    public Node(T data) {
        this.data = data;
        next = null;
    }

    public T getData() {
        return data;
    }

    public Node<T> getNext() {
        return next;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }
}

class LinkedListIterator<T> implements Iterator<T> {
    Node<T> curr;

    public  LinkedListIterator(LinkedList<T> list) {
        curr = list.getHead();
    }

    @Override
    public boolean hasNext() {
        return curr != null;
    }

    @Override
    public T next() {
        Node<T> node = curr;
        curr = curr.getNext();
        return node.getData();
    }
}

class LinkedList<T> implements Iterable<T> {
    private Node<T> head, curr;
    private int size;

    public LinkedList() {
        this.head = null;
        size = 0;
    }

    public void add(T elem){
        if (head == null){
            head = new Node<>(elem);
            curr = head;
        } else {
            curr.setNext(new Node<>(elem));
            curr = curr.getNext();
        }

        size++;
    }

    public int size() {
        return size;
    }

    public Node<T> getHead() {
        return head;
    }

    @Override
    public Iterator<T> iterator() {
        return new LinkedListIterator<>(this);
    }
}

public class Exercise1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        char mode = sc.next().charAt(0);
        sc.nextLine(); // consume rest of line

        if (mode == 'S') {
            handleMode(sc, n, Function.identity());
        } else if (mode == 'I') {
            handleMode(sc, n, Integer::parseInt);
        } else {
            throw new IllegalArgumentException("Unknown mode: " + mode);
        }

        sc.close();
    }

    private static <T> void handleMode(
            Scanner sc,
            int n,
            Function<String, T> parser
    ) {
        LinkedList<T> list = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) {
                i--;
                continue;
            }

            String[] parts = line.split("\\s+", 2);
            String command = parts[0];

            switch (command) {
                case "A":
                    if (parts.length < 2) {
                        throw new IllegalArgumentException("Missing value for A command");
                    }
                    T value = parser.apply(parts[1]);
                    list.add(value);
                    break;

                case "S":
                    System.out.println(list.size());
                    break;

                case "Q":
                    Iterator<T> it = list.iterator();
                    while(it.hasNext()) {
                        System.out.println(it.next());
                    }

                    break;

                default:
                    throw new IllegalArgumentException("Unknown command: " + command);
            }
        }
    }
}
