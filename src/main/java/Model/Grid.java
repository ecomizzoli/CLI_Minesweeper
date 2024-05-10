package Model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import Enums.CellStatus;
import Interfaces.CopyableInterface;
import Model.Custom_DS.Cell;

/**
 * Class encapsulating the grid representation of a GameMap. Provides utility methods for its building and the retrieval of cells.
 */
public class Grid implements CopyableInterface<Grid> {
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
     * @return Returns null if the grid does not contain the place (x, y). Otherwise, the cell.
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
    public List<Cell> getFlatListOfCells() {
        List<Cell> cells = new ArrayList<>();

        // flatten cells
        Arrays.stream(this.cells)
            .forEach(x -> {
                cells.addAll(List.of(x));
            });
        
        return cells;
    }

    public void setCells(Cell[][] cells) {
        this.cells = cells;
    }

    public int getTotalNumberOfCells() {
        return this.cells[0].length * this.cells.length;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Grid)) return false;

        Grid that = (Grid) other;
        if (this.cells.length != that.cells.length) return false;
        if (this.cells[0].length != that.cells[0].length) return false;

        for (int i = 0; i < this.cells.length; i++) {
            for (int j = 0; j < this.cells[0].length; j++) {
                if (!this.cells[i][j].equals(that.cells[i][j])) return false;
            }
        }
        return true;
    }
    /**
     * Softer version of equals. Here we only see if the coordinate and the value is equal. Visibility is not important.
     * @param other Grid
     * @return
     */
    public boolean valuesConformant(Grid other) {
        Grid that = (Grid) other;
        if (this.cells.length != that.cells.length) return false;
        if (this.cells[0].length != that.cells[0].length) return false;

        for (int i = 0; i < this.cells.length; i++) {
            for (int j = 0; j < this.cells[0].length; j++) {
                if ( !this.cells[i][j].getX().equals(that.cells[i][j].getX())) return false;
                if ( this.cells[i][j].getY() != that.cells[i][j].getY()) return false;

                if ( this.cells[i][j].getValue() != 
                        that.cells[i][j].getValue()) 
                    return false;
            }
        }
        return true;
    }

    /**
     * @return returns deep copy of the current grid. Thus changes to cells inside the new grid do not affect the original
     */
    @Override
    public Grid copy() {
        Grid newGrid = new Grid(this.cells.length, this.cells[0].length);
        
        for (int i = 0; i < this.cells.length; i++) {
            for (int j = 0; j < this.cells[0].length; j++) {
                Cell newCell = this.cells[i][j].copy();

                newGrid.set(i, j, newCell);
            }
        }

        return newGrid;
    }

    @Override
    public String toString() {
        StringBuffer buf = new StringBuffer();
        for (int j = 0; j < this.cells[0].length; j++) {
            for (int i = 0; i < this.cells.length; i++) {
                buf.append(beautify(this.cells[i][j]));
            }
            buf.append("\n");
        }
        return buf.toString();
    }

    // TODO Temp
    private static String beautify(Cell cell) {
        if (cell.getStatus() == CellStatus.FLAGGED) return "F";
        // if (cell.getStatus() == CellStatus.HIDDEN) return "·";

        if (cell.getValue() == 0) return "·";
        if (cell.getValue() == -1) return "B";
        else return String.valueOf(cell.getValue());
    }
}
