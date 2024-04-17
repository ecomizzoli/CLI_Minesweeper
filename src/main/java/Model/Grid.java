package Model;

import Model.Custom_DS.Cell;

/**
 * Class encapsulating the grid representation of a GameMap. Provides utility methods for its building and the retrieval of cells.
 */
public class Grid {
    private Cell[][] cells;

    public Grid(int hLength, int vLength) {
        this.cells = new Cell[hLength][vLength];
        for (int i = 0; i < this.cells.length; i++) {
            for (int j = 0; j < this.cells[0].length; j++) {
                this.cells[i][j] = new Cell(i, j);
            }
        }
    }

    /**
     * Subtitutes the cell in x, y, with the one given as parameter
     * @param x coordinate
     * @param y coordinate
     * @param cell to insert at x, y
     * @return Returns false if the grid does not contain the place (x, y). Otherwise, true.
     */
    public boolean set(int x, int y, Cell cell) {
        // If index out of bounds
        if (x < 0 || x >= this.cells.length ||
            y < 0 || y >= this.cells[0].length) {
                return false;
            }

        this.cells[x][y] = cell;
        return true;
    }

    /**
     * Returns the cell kept at x, y
     * @param x coordinate
     * @param y coordinate
     * @return Cell present in x, y
     * @return Returns null if the grid does not contain the place (x, y). Otherwise, true.
     */
    public Cell get(int x, int y) {

        // If index out of bounds
        if (x < 0 || x >= this.cells.length ||
            y < 0 || y >= this.cells[0].length) {
                return null;
            }

        return this.cells[x][y];
    }
    public Cell[][] getCells() {
        return this.cells;
    }
    public void setCells(Cell[][] cells) {
        this.cells = cells;
    }

    /**
     * @return returns deep copy of the current grid. Thus changes to cells inside the grid do not affect the original
     */
    public Grid copy() {
        Grid newGrid = new Grid(this.cells.length, this.cells[0].length);
        
        for (int i = 0; i < this.cells.length; i++) {
            for (int j = 0; j < this.cells[0].length; j++) {
                Cell newCell = this.cells[i][j].copy();

                newGrid.set(j, i, newCell);
            }
        }

        return newGrid;
    }
}
