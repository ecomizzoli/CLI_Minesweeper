package Model;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import Enums.CellStatus;
import Enums.GameMode;
import Exceptions.MapUnsolvableException;
import Interfaces.CopyableInterface;
import Model.Custom_DS.Cell;
import Model.Planning.MapFinder;

/**
 * Is a single instance whose job is to represent the game map and every other parameter required to its building
 */
public class GameMap implements CopyableInterface<GameMap>, Comparable<GameMap> {
    private Grid grid;
    private int nBombs;

    /**
     * Map is implemented as array of arrays. The external array goes horizontally.
     * Example: this.cells[3] returns the 4-th column of values inside the map.
     * @param hLength Number of possible x values
     * @param vLength Number of possible y values
     * @param nBombs Number of bombs to be put on the map
     * @throws MapUnsolvableException if there are too many bombs
     */
    public GameMap(int hLength, int vLength, int nBombs, GameMode mode) throws MapUnsolvableException {
        
        boolean densityFine = densityCheck(hLength, vLength, nBombs, mode);
        if (!densityFine)
            throw new MapUnsolvableException();

        this.grid = new Grid(hLength, vLength);
        this.nBombs = nBombs;
    }
    private GameMap(Grid grid, int nBombs) {
        this.grid = grid.copy();
        this.nBombs = nBombs;
    }

    @Override
    public GameMap copy() {
        GameMap newMap = new GameMap(this.grid, this.nBombs);
        return newMap;
    }

    @Override
    public int compareTo(GameMap o) {
        return this.countBombs() - o.countBombs();
    }

    /**
     * 
     * @param hLength of the map
     * @param vLength of the map
     * @param nBombs on the map
     * @param mode the gameMode used
     * @return false if there's surely no way of having a solvable map with these many bombs
     */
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
        
        Cell[][] cells = this.grid.getCells();
        int hLength = cells.length;
        int vLength = cells[0].length;

        int bombsToPlace = this.nBombs;
        Random rdm = new Random();

        while (bombsToPlace > 0) {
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
            bombsToPlace--;
        }
    }

    public void findNoGuessMap(int clickX, int clickY) {
        MapFinder finder = new MapFinder(this, clickX, clickY);
        Grid grid = finder.findSolution();
        this.grid = grid;
    }

    /**
     * Changes the values of cells in accordance to the present bombs
     */
    public void fillValues() {
        // TODO Suboptimal
        Cell[][] cells = this.grid.getCells();

        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[0].length; j++) {

                // If bombs, nothing to do
                Cell curCell = cells[i][j];
                if (curCell.getValue() == -1)
                    continue;

                // Read clockwise
                List<Cell> neighbouringCells = this.getNeighbours(i, j);
                int totalBombs = countBombs(neighbouringCells);

                curCell.setValue(totalBombs);
            }
        }
    }

    public List<Cell> getCellsWithBombs() {
        return getCellsFilteringBombs(true);
    }
    public List<Cell> getCellsWithoutBombs() {
        return getCellsFilteringBombs(false);
    }
    private List<Cell> getCellsFilteringBombs(boolean yes) {
        return this.grid.getFlatListOfCells().stream()
            .filter(x -> yes == (x.getValue() == -1))
            .collect(Collectors.toCollection(LinkedList::new)); // collected this way, the list is modifiable
    }

    public int countBombs() {
        return countBombs(this.getCellsWithBombs());
    }
    public static int countBombs(List<Cell> listOfCells) {
        return (int) listOfCells.stream()
                .filter(x -> x.getValue() == -1)
                .count();
    }

    public List<Cell> getNeighbours(Cell cell) {
        return getNeighbours(cell.getX().getInteger(), cell.getY());
    }
    
    /**
     * @param x
     * @param y
     * @return returns list of non-null neighbours around coordinates x, y.
     */
    public List<Cell> getNeighbours(int x, int y) {

        // Read clockwise
        List<Cell> neighbours = new LinkedList<>();
        neighbours.add(this.grid.get(x, y+1));
        neighbours.add(this.grid.get(x+1, y+1));
        neighbours.add(this.grid.get(x+1, y));
        neighbours.add(this.grid.get(x+1, y-1));
        neighbours.add(this.grid.get(x, y-1));
        neighbours.add(this.grid.get(x-1, y-1));
        neighbours.add(this.grid.get(x-1, y));
        neighbours.add(this.grid.get(x-1, y+1));
        
        return neighbours.stream()
            .filter(el -> el != null)
            .collect(Collectors.toCollection(LinkedList::new));
    }

    /**
     * 
     * @param x
     * @param y
     * @return returns true if the bomb in x, y has a bomb
     */
    public boolean hasExploded(int x, int y) {
        Cell clickedCell = this.grid.get(x, y);

        return clickedCell.getValue() == -1;
    }

    /**
     * Uncovers hidden cells depending on where the click was done
     * @param map
     * @param clickX
     * @param clickY
     */
    public void flood(int clickX, int clickY) {
        Cell cell = this.grid.get(clickX, clickY);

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

        // RECURSION: expand to neighbours. Read clockwise
        flood(clickX, clickY + 1);
        flood(clickX + 1, clickY + 1);
        flood(clickX + 1, clickY);
        flood(clickX + 1, clickY - 1);
        flood(clickX, clickY - 1);
        flood(clickX - 1, clickY - 1);
        flood(clickX - 1, clickY);
        flood(clickX - 1, clickY + 1);
    }

    public boolean setFlag(int clickX, int clickY) {
        Cell cell = this.grid.get(clickX, clickY);
        if (cell == null)
            return false;

        if (cell.getStatus() == CellStatus.HIDDEN) {
            cell.setStatus(CellStatus.FLAGGED);
        }
        return true;
    }
    public boolean unsetFlag(int clickX, int clickY) {
        Cell cell = this.grid.get(clickX, clickY);
        if (cell == null)
            return false;

        if (cell.getStatus() == CellStatus.FLAGGED) {
            cell.setStatus(CellStatus.HIDDEN);
        }
        return true;
    }
    public static int countFlags(List<Cell> cells) {
        return (int) cells.stream()
                    .filter(x -> x.getStatus() == CellStatus.FLAGGED)
                    .count();
    } 

    // GETTERS AND SETTERS

    public Grid getGrid() {
        return this.grid;
    }
    public int getnBombs() {
        return nBombs;
    }
    public void setGrid(Grid grid) {
        this.grid = grid;
    }
    public void setnBombs(int nBombs) {
        this.nBombs = nBombs;
    }
}
