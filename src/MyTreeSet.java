import java.util.Comparator;
import java.util.Iterator;

public interface MyTreeSet extends Iterable {

    boolean add(E value);

    boolean remove(Object value);

    boolean contains(Object value);

    int size();

    void clear();

    Comparator<? super E> comparator();

    Iterator<E> iterator();

    Iterator<E> descendingIterator();

    MyTreeSet<E> descendingSet();
}