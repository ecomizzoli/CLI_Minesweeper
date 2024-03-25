package Model.Custom_DS;

public class GameMap {
    private Cell[][] cells;
    private final int nBombs;

    // TODO Handle too many bombs
    /**
     * Map is implemented as array of arrays. The external array goes horizontally.
     * Example: this.cells[3] returns the 4-th column of values inside the map.
     * @param hLength
     * @param vLength
     * @param nBombs
     */
    public GameMap(int hLength, int vLength, int nBombs) {
        this.cells = new Cell[hLength][vLength];
        for (int i = 0; i < this.cells.length; i++) {
            for (int j = 0; j < this.cells[0].length; j++) {
                this.cells[i][j] = new Cell(i, j);
            }
        }
        this.nBombs = nBombs;
    }

    /**
     * Returns value of cell given
     * @param x coordinate
     * @param y coordinate
     * @return Cell
     */
    public Cell getSingleCell(int x, int y) {
        if (x < 0 || x >= cells.length) return null;
        if (y < 0 || y >= cells[0].length) return null;

        return cells[x][y];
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
