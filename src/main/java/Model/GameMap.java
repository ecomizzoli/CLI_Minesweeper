package Model;

import java.util.List;
import java.util.Random;

import Enums.CellStatus;
import Enums.GameMode;
import Exceptions.MapUnsolvableException;
import Model.Custom_DS.Cell;
import Model.Planning.MapFinder;

/**
 * Is a single instance whose job is to represent the game map and every other parameter required to its building
 */
public class GameMap {
    private Cell[][] cells;
    private final int nBombs;

    /**
     * Map is implemented as array of arrays. The external array goes horizontally.
     * Example: this.cells[3] returns the 4-th column of values inside the map.
     * @param hLength Number of possible x values
     * @param vLength Number of possible y values
     * @param nBombs Number of bombs to be put on the map
     * @throws MapUnsolvableException if there are too many bombs
     */
    public GameMap(int hLength, int vLength, int nBombs, GameMode mode) throws MapUnsolvableException {
        
        boolean tooManyBombs = densityCheck(hLength, vLength, nBombs, mode);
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

    private boolean densityCheck(int hLength, int vLength, int nBombs, GameMode mode) {
        int totalCells = hLength * vLength;

        switch (mode) {
            case RANDOM:
                // If all cells with bombs -> impossible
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

    public void placeRandomly(GameMode mode, int clickX, int clickY) {
        
        Cell[][] cells = this.cells;
        int hLength = cells.length;
        int vLength = cells[0].length;

        int nBombs = this.nBombs;
        Random rdm = new Random();

        while (nBombs > 0) {
            int newX = rdm.nextInt(hLength);
            int newY = rdm.nextInt(vLength);

            // Check if bombs is inside safe radius of first click
            if (mode != GameMode.RANDOM) {
                if (newX >= clickX - 1 && newX <= clickX + 1 &&
                    newY >= clickY - 1 && newY <= clickY + 1)
                    continue;
            }

            Cell cell = cells[newX][newY];
            if (cell.getValue() == -1) // If bomb already present
                continue;

            cell.setValue(-1);
            nBombs--;
        }

        // TODO Implement SAFE game mode.

    }

    public void placePrecisely(Object object) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'placePrecisely'");
    }

    public void fillValues() {
        // TODO Suboptimal
        Cell[][] cells = this.cells;

        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[0].length; j++) {

                // If bombs, nothing to do
                Cell curCell = cells[i][j];
                if (curCell.getValue() == -1)
                    continue;

                // Read clockwise
                List<Cell> neighbouringCells = this.getNeighbours(i, j);
                int totalBombs = this.countBombs(neighbouringCells);

                curCell.setValue(totalBombs);
            }
        }
    }

    private int countBombs(List<Cell> listOfCells) {
        return (int) listOfCells.stream()
            .filter(x -> x != null)
            .filter(x -> x.getValue() == -1)
            .count();
    }

    public List<Cell> getNeighbours(Cell cell) {
        return getNeighbours(cell.getX().getInteger(), cell.getY());
    }

    public List<Cell> getNeighbours(int x, int y) {

        // Read clockwise
        return List.of(
            this.getSingleCell(x, y+1),
            this.getSingleCell(x+1, y+1),
            this.getSingleCell(x+1, y),
            this.getSingleCell(x+1, y-1),
            this.getSingleCell(x, y-1),
            this.getSingleCell(x-1, y-1),
            this.getSingleCell(x-1, y),
            this.getSingleCell(x-1, y+1)
        );
    }

    public boolean hasExploded(int x, int y) {
        Cell clickedCell = this.getSingleCell(x, y);

        return clickedCell.getValue() == -1;
    }

    /**
     * Click is normal. No set/unset actions
     * @param map
     * @param clickX
     * @param clickY
     */
    public void flood(int clickX, int clickY) {
        Cell cell = this.getSingleCell(clickX, clickY);

        // BASE 1: fell out of the map
        if (cell == null)
            return;

        // BASE 2: already visited
        if (cell.getStatus() == CellStatus.VISIBLE)
            return;
            
        cell.setStatus(CellStatus.VISIBLE);
        
        // BASE 3: bombs around. Flooding stops
        if (cell.getValue() != 0)
            return;

        // RECURSION: expand to neighbours
        this.flood(clickX - 1, clickY);
        this.flood(clickX, clickY - 1);
        this.flood(clickX + 1, clickY);
        this.flood(clickX, clickY + 1);
    }

    public void setFlag(int clickX, int clickY) {
        Cell cell = this.getSingleCell(clickX, clickY);
        if (cell == null)
            throw new NullPointerException();

        if (cell.getStatus() == CellStatus.HIDDEN) {
            cell.setStatus(CellStatus.FLAGGED);
        }
    }
    public void unsetFlag(int clickX, int clickY) {
        Cell cell = this.getSingleCell(clickX, clickY);
        if (cell == null)
            throw new NullPointerException();

        if (cell.getStatus() == CellStatus.FLAGGED) {
            cell.setStatus(CellStatus.HIDDEN);
        }
    }

    public void fillNoGuessing(int clickX, int clickY) {
        this.cells = MapFinder.solve(this.cells.length, this.cells[0].length, clickX, clickY, nBombs);
    }

    // GETTERS AND SETTERS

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
