package Model.Custom_DS;

import Enums.CellStatus;

public class Cell {
    private CharedInt x;
    private int y;

    private int value;
    private CellStatus cellStatus;

    public Cell(int x, int y) {
        this.x = new CharedInt(x);
        this.y = y;

        this.value = 0;
        this.cellStatus = CellStatus.HIDDEN;
    }

    public CharedInt getX() {
        return x;
    }
    public void setX(CharedInt x) {
        this.x = x;
    }
    public int getY() {
        return y;
    }
    public void setY(int y) {
        this.y = y;
    }
    public int getValue() {
        return value;
    }
    public void setValue(int value) {
        this.value = value;
    }
    public CellStatus getStatus() {
        return this.cellStatus;
    }
    public void setStatus(CellStatus status) {
        this.cellStatus = status;
    }
}
