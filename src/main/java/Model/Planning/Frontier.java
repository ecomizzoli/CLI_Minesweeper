package Model.Planning;

import java.util.List;

public interface Frontier<T> {

    /**
     * @return the first element to be considered, depending on the type of the frontier. Element is removed from the frontier
     */
    public T poll();

    /**
     * @param node to be checked
     * @return true if the frontier contains such node, otherwise false
     */
    public boolean contains(T node);

    /**
     * @return if no elements are present in the frontier
     */
    public boolean isEmpty();

    /**
     * @param elements to be added to the frontier
     */
    public void addAll(List<T> elements);

    /**
     * @param node to be added to the frontier
     */
    public void add(T node);
}
