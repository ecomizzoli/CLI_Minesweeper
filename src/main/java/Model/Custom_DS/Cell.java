package Model.Custom_DS;

import Enums.CellStatus;
import Interfaces.CellInterface;
import Interfaces.CopyableInterface;

public class Cell implements CellInterface, CopyableInterface<Cell> {
    private CharedInt x;
    private int y;

    private int value;
    private CellStatus cellStatus;

    public Cell(int x, int y) {
        this(x, y, 0);
    }
    
    public Cell(int x, int y, int value) {
        this.x = new CharedInt(x);
        this.y = y;

        this.value = value;
        this.cellStatus = CellStatus.HIDDEN;
    }

    @Override
    public boolean equals(Object other) {
        if ( !(other instanceof Cell) ) return false;

        Cell that = (Cell) other;
        if (!this.x.equals(that.getX())) return false;
        if (this.y != that.getY()) return false;
        if (this.value != that.getValue()) return false;
        if (this.cellStatus != that.getStatus()) return false;

        return true;
    }

    @Override
    public Cell copy() {
        Cell newCell = new Cell(this.x.getInteger(), this.y);
        newCell.setValue(this.getValue());
        newCell.setStatus(this.getStatus());

        return newCell;
    }

    @Override
    public String toString() {
        return "(" + this.x.getString() + ", " + this.y + ")";
    }

    // GETTERS AND SETTERS

    @Override
    public CharedInt getX() {
        return x;
    }
    public void setX(CharedInt x) {
        this.x = x;
    }
    @Override
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
    @Override
    public int getValue() {
        return value;
    }
    public void setValue(int value) {
        this.value = value;
    }
    @Override
    public CellStatus getStatus() {
        return this.cellStatus;
    }
    public void setStatus(CellStatus status) {
        this.cellStatus = status;
    }
}
