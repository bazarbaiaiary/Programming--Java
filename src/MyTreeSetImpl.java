import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.AbstractSet;

public class MyTreeSetImpl extends AbstractSet
        implements MyTreeSet <E> {

    private class Node {
        E value;
        Node left;
        Node right;
        Node parent;

        Node(E value, Node parent) {
            this.value = value;
            this.parent = parent;
        }
    }

    private Node root;
    private int size;

    private Comparator<? super E> comparator;

    private boolean reversed;

    // Конструктор без параметров
    public MyTreeSetImpl() {
        this.comparator = null;
        this.reversed = false;
    }

    // Конструктор с Comparator
    public MyTreeSetImpl(Comparator<? super E> comparator) {
        this.comparator = comparator;
        this.reversed = false;
    }

    // Сравнение элементов
    private int compare(E a, E b) {
        if (comparator != null) {
            return comparator.compare(a, b);
        }
        @SuppressWarnings("unchecked")
        Comparable<? super E> comparable =
                (Comparable<? super E>) a;
        return comparable.compareTo(b);
    }

    // Добавление элемента
    @Override
    public boolean add(E value) {

        if (root == null) {
            root = new Node(value, null);
            size++;
            return true;
        }

        Node current = root;

        while (true) {

            int result = compare(value, current.value);

            if (result == 0) {
                return false;
            }

            if (result < 0) {

                if (current.left == null) {
                    current.left = new Node(value, current);
                    size++;
                    return true;
                }

                current = current.left;

            } else {

                if (current.right == null) {
                    current.right = new Node(value, current);
                    size++;
                    return true;
                }

                current = current.right;
            }
        }
    }
}