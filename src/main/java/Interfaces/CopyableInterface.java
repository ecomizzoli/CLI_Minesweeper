package Interfaces;

public interface CopyableInterface<T> {
    
    /**
     * @return returns deep copy of the object. All objects present inside this class, and its subclasses must be copies.
     */
    public T copy();
}
