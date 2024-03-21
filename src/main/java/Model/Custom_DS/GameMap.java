package Model.Custom_DS;

public class GameMap {
    private Cell[][] cells;
    private final int nBombs;

    // TODO Handle too many bombs
    public GameMap(int hLength, int vLength, int nBombs) {
        this.cells = new Cell[hLength][vLength];
        this.nBombs = nBombs;
    }


    public Cell[][] getCells() {
        return cells;
    }
    public void setCells(Cell[][] cells) {
        this.cells = cells;
    }
    public int getnBombs() {
        return nBombs;
    }
}
