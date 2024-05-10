package Model.Planning;

import java.util.Arrays;
import java.util.HashSet;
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
     * @param inputMap Map with at least the bombs.
     * @return returns if the map can be solved with the previous assumptions
     */
    public static boolean isAutoSolvable(GameMap inputMap, int clickX, int clickY) {
        GameMap map = prepareMap(inputMap, clickX, clickY);

        // PREPARE CELLS
        Cell initialCell = map.getGrid().get(clickX, clickY);
        if (initialCell == null) return false;
        initialCell.setStatus(CellStatus.VISIBLE);

        Set<Cell> curCells = getVisibleAndNumberedCells(map);

        // Different from "seenCells". Here are cells that have no utility in solving the problem. They might be re-added by expansions of nearby cells.
        Set<Cell> exhaustedCells = new HashSet<>();
        
        int nBombs = map.getnBombs();
        Cell[] iteratedCells = curCells.toArray(new Cell[0]); // Make copy to avoid concurrentException
        List<Cell> neighbours;
        int nFlags = 0;
        boolean madeProgress = false;

        while (true) {
            for (Cell cell : iteratedCells) {
                neighbours = map.getNeighbours(cell);

                // Exhausted cells are not considered
                if (exhaustedCells.contains(cell)) {
                    curCells.remove(cell);
                    continue;
                }
                
                // If 0-cell -> flood. Cell is now exhausted
                if (cell.getValue() == 0) {
                    curCells.remove(cell);
                    exhaustedCells.add(cell);
                    
                    map.flood(cell.getX().getInteger(), cell.getY());
                    curCells.addAll(getVisibleAndNumberedCells(map));
                    
                    madeProgress = true;
                }
                
                // NUMBERED CELLS
                
                // 1. #Flags == Cell value -> uncover other hidden neighbours
                else if (areNeighbouringCellsUncoverable(cell.getValue(), neighbours)) {
                    List<Cell> getUncoverableNeighbours = getHiddenNeighbours(neighbours);
                    uncoverUnflagged(getUncoverableNeighbours);
                    
                    curCells.addAll(getUncoverableNeighbours);
                    curCells.remove(cell);
                    exhaustedCells.add(cell); // cell exhausted
                    
                    madeProgress = true;
                }
                
                // 2. #Hidden == Cell value -> flag all hidden neighbours
                else if (areNeighbouringCellsFlaggable(cell.getValue(), neighbours)) {
                    
                    curCells.remove(cell);
                    exhaustedCells.add(cell);
                    
                    // See how many flags must be added, maybe some flags are already present!!!
                    int numberOfNewFlags = cell.getValue() - GameMap.countFlags(neighbours);
                    nFlags += numberOfNewFlags;
                    flagUncovered(neighbours);
                    madeProgress = true;
                }

                // System.out.println(map.getGrid());
            }
            
            // All bombs found?
            if (nFlags == nBombs) return true;
            
            // If not all bombs found and no progress done
            if (!madeProgress) return false;
            
            // Recycle through all cells, and obtain other stuff
            madeProgress = false;
            iteratedCells = curCells.toArray(new Cell[0]);
        }
    }

    protected static GameMap prepareMap(GameMap inputMap, int clickX, int clickY) {
        GameMap map = inputMap.copy(); // Make copy to avoid collateral changes

        map.fillValues();
        map.flood(clickX, clickY);
        return map;
    }

    // EXTRACTORS, BOOLEAN CHECKERS

    private static boolean areNeighbouringCellsUncoverable(int value, List<Cell> neighbours) {
        int numOfFlags = (int) neighbours.stream()
            .filter(x -> x.getStatus() == CellStatus.FLAGGED)
            .count();
        
        return numOfFlags == value;
    }
    private static boolean areNeighbouringCellsFlaggable(int value, List<Cell> neighbours) {
        int numOfHidden = (int) neighbours.stream()
            .filter(x -> x.getStatus() != CellStatus.VISIBLE) // Hidden or already flagged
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
     * @return returns set of cells that are visible.
     */
    private static Set<Cell> getVisibleAndNumberedCells(GameMap map) {
        return Arrays.stream(map.getGrid().getCells())
            .flatMap(Arrays::stream)
            .filter(x -> x.getStatus() == CellStatus.VISIBLE)
            .filter(x -> x.getValue() >= 1)
            .collect(Collectors.toSet());
    }
}
