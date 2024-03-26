package Model.Custom_DS;

import Enums.GameMode;
import Exceptions.MapUnsolvableException;

public class GameMap {
    private Cell[][] cells;
    private final int nBombs;

    /**
     * Map is implemented as array of arrays. The external array goes horizontally.
     * Example: this.cells[3] returns the 4-th column of values inside the map.
     * @param hLength Number of possible x values
     * @param vLength Number of possible y values
     * @param nBombs Number of bombs to be put on the map
     * @throws MapUnsolvableException 
     */
    public GameMap(int hLength, int vLength, int nBombs, GameMode mode) throws MapUnsolvableException {
        
        // TODO Handle too many bombs
        boolean tooManyBombs = checkDoable(hLength, vLength, nBombs, mode);
        if (tooManyBombs)
            throw new MapUnsolvableException();

        this.cells = new Cell[hLength][vLength];
        for (int i = 0; i < this.cells.length; i++) {
            for (int j = 0; j < this.cells[0].length; j++) {
                this.cells[i][j] = new Cell(i, j);
            }
        }
        this.nBombs = nBombs;
    }

    private boolean checkDoable(int hLength, int vLength, int nBombs, GameMode mode) {
        int totalCells = hLength * vLength;

        switch (mode) {
            case RANDOM:
                // If all cells with bombs => impossible
                if (nBombs >= totalCells)
                    return false;
                return true;

            case RANDOM_SAFE:
            case NO_GUESS:
                if (nBombs > totalCells - 9)
                    return false;
                return true;

            default:
                System.err.println("Default?? " + mode);
                return true;
        }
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
