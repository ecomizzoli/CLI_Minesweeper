package Exceptions;

public class InexistantCellException extends Exception {
    public InexistantCellException() {
        super();
    }
    public InexistantCellException(String message) {
        super(message);
    }
}
