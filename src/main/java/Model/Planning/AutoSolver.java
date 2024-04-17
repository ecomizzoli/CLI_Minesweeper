package Model.Planning;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import Enums.CellStatus;
import Model.GameMap;
import Model.Custom_DS.Cell;

/**
 * Class with utility functions that solve automatically with logic a rules a given map.
 */
public abstract class AutoSolver {
    /**
     * Given a map, this function returns true if the map can be solved from the given coordinates by applying two rules:
     *  <ol>
     *      <li>If the number of nearby flags is equal to the value of the cell -> all other uncovered cells can be uncovered</li>
            <li>If the number of hidden cells is equal to the value of the cell -> all uncovered cells can be flagged</li>
        </ol>
     * @param map Map with at least the bombs. Values should not be filled.
     * @return returns if the map can be solved with the previous assumptions
     */
    public static boolean isAutoSolvable(GameMap map) {
        map.fillValues();

        int nBombs = map.getnBombs();
        Set<Cell> setOfNumberedCells = getNumberedCells(map);
        Cell[] iteratedCells = setOfNumberedCells.toArray(new Cell[0]); // Make copy to avoid concurrentException

        List<Cell> neighbours;
        int flags = 0;
        boolean madeProgress = false;

        while (true) {
            for (Cell cell : iteratedCells) {
                neighbours = map.getNeighbours(cell);
    
                // 1. #FLAGS == Cell value -> uncover other hidden neighbours
                if (areNeighbouringCellsUncoverable(cell.getValue(), neighbours)) {
                    List<Cell> getUncoverableNeighbours = getHiddenNeighbours(neighbours);
                    uncoverUnflagged(getUncoverableNeighbours);
                    
                    setOfNumberedCells.addAll(getUncoverableNeighbours);
                    setOfNumberedCells.remove(cell);
    
                    madeProgress = true;
                }
    
                // 2. #Hidden == Cell value -> flag all hidden neighbours
                else if (areNeighbouringCellsFlaggable(cell.getValue(), neighbours)) {
                    flagUncovered(neighbours);
                    
                    setOfNumberedCells.remove(cell);
    
                    flags += cell.getValue();
                    madeProgress = true;
                }
            }
            
            // All bombs found?
            if (flags == nBombs) return true;

            // If not all bombs found and no progress done
            if (!madeProgress)
                return false;

            // Recycle through all cells, and obtain other stuff
            madeProgress = false;
            iteratedCells = setOfNumberedCells.toArray(new Cell[0]);
        }
    }

    private static boolean areNeighbouringCellsUncoverable(int value, List<Cell> neighbours) {
        int numOfFlags = (int) neighbours.stream()
            .filter(x -> x.getStatus() == CellStatus.FLAGGED)
            .count();
        
        return numOfFlags == value;
    }
    private static boolean areNeighbouringCellsFlaggable(int value, List<Cell> neighbours) {
        int numOfHidden = (int) neighbours.stream()
            .filter(x -> x.getStatus() == CellStatus.HIDDEN)
            .count();

        return numOfHidden == value;
    }

    /**
     * @param neighbours from which to scan
     * @return returns only those cells that are not visible
     */
    private static List<Cell> getHiddenNeighbours(List<Cell> neighbours) {
        return neighbours.stream()
            .filter(x -> x.getStatus() == CellStatus.HIDDEN)
            .toList();
    }
    /**
     * Uncovers (makes visible) all cells that do not have a flag set on them.
     * @param toUnflag
     */
    private static void uncoverUnflagged(List<Cell> toUnflag) {
        toUnflag.stream()
            .forEach(x -> x.setStatus(CellStatus.VISIBLE));
    }
    /**
     * Puts a flag on every cell that is uncovered (not visible)
     * @param neighbours
     */
    private static void flagUncovered(List<Cell> neighbours) {
        neighbours.stream()
            .filter(x -> x.getStatus() == CellStatus.HIDDEN)
            .forEach(x -> x.setStatus(CellStatus.FLAGGED));
    }

    /**
     * @param map in which cells are located
     * @return returns set of cells that are visible and have at least one bomb around them.
     */
    private static Set<Cell> getNumberedCells(GameMap map) {
        return Arrays.stream(map.getGrid().getCells())
            .flatMap(Arrays::stream)
            .filter(x -> x.getValue() >= 1)
            .collect(Collectors.toSet());
    }

}
