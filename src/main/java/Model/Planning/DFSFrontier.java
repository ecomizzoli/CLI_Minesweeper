package Model.Planning;

import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

import Interfaces.Frontier;

/**
 * Frontier implemented using depth-first search.
 * This frontier acts as a stack, thus LIFO.
 */
public class DFSFrontier<T> implements Frontier<T> {

    private LinkedList<T> list;

    public DFSFrontier() {
        this.list = new LinkedList<>();
    }

    @Override
    public T poll() {
        try {
            T el = list.removeLast();
            return el;
        } catch (NoSuchElementException e) {
            return null;
        }
    }

    @Override
    public boolean contains(T node) {
        return list.contains(node);
    }

    @Override
    public boolean isEmpty() {
        return list.size() == 0;
    }

    @Override
    public void addAll(List<T> elements) {
        list.addAll(elements);
    }

    @Override
    public void add(T node) {
        list.add(node);
    }

    public int size() {
        return list.size();
    }
}
