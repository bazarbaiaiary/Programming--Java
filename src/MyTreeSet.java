import java.util.Comparator;
import java.util.Iterator;

public interface MyTreeSet<E> extends Iterable<E> {

    boolean add (E value);

    boolean remove(Object value);

    boolean contains(Object value);

    int size();

    void clear();

    // Добавление элемента

    Comparator<? super E> comparator();

    Iterator<E> iterator();

    Iterator<E> descendingIterator();

    MyTreeSet<E> descendingSet();
}