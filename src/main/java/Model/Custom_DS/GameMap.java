package Model.Custom_DS;

public class GameMap {
    private Cell[][] cells;
    private int nBombs;

    public GameMap(int hLength, int vLength, int nBombs) {
        this.cells = new Cell[hLength][vLength];
        this.nBombs = nBombs;
    }
}
