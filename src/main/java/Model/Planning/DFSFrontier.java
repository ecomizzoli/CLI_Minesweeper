package Model.Planning;

import java.util.LinkedList;
import java.util.List;

public class DFSFrontier<T> implements Frontier<T> {

    private LinkedList<T> list;

    public DFSFrontier() {
        this.list = new LinkedList<>();
    }

    @Override
    public T poll() {
        return list.removeLast();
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
}
