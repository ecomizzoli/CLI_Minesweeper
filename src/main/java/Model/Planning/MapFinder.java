package Model.Planning;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

import Model.GameMap;
import Model.Grid;
import Model.Custom_DS.Cell;

/**
 * Class that creates an AI/Planning-like problem to solve the task of finding a map where no guesses are required to solve the map.
 */
public class MapFinder {
    
    private final GameMap initialMap;
    private final int targetBombs;
    private final int clickX, clickY;
    private final Random seed;

    public MapFinder(GameMap map, int clickX, int clickY) {
        this(map, clickX, clickY, null);
    }

    public MapFinder(GameMap map, int clickX, int clickY, Integer seed) {
        this.clickX = clickX;
        this.clickY = clickY;
        if (seed != null) this.seed = new Random(seed);
        else this.seed = new Random();

        this.initialMap = map.copy();
        this.targetBombs = map.getnBombs(); // We want to reach this many bombs
        this.initialMap.setnBombs(0); // We start from 0 bombs, and grow up
    }

    // NEW
    public Grid findSolution() {
        Set<BombsRecord> seenRecords = new HashSet<>();
        GameMap curMap = this.initialMap;

        return findSolution(seenRecords, curMap);
    }
    public Grid findSolution(Set<BombsRecord> seenRecords, GameMap curMap) {
        BombsRecord record = obtainBombsRecord(curMap);
        
        // BASE CASE - ALREADY SEEN -> TERMINATE BRANCH
        if (seenRecords.contains(record)) return null;
        seenRecords.add(record);

        // BASE CASE - NOT SOLVABLE -> TERMINATE BRANCH
        // if not solvable with x bombs, won't be solvable with more than x bombs.
        boolean solvable = AutoSolver.isAutoSolvable(curMap, this.clickX, this.clickY);
        if (!solvable) return null;

        // BASE CASE - FOUND -> RETURN SOLUTION
        if (curMap.countBombs() == this.targetBombs) {
            System.out.println("DEBUG - Size of seen records: " + seenRecords.size()
            );
            return curMap.getGrid();
        }

        // RECURSIVE CASE - EXPAND CURRENT MAP
        return handleMapExpansion(seenRecords, curMap);
    }
    private Grid handleMapExpansion(Set<BombsRecord> seenRecords, GameMap baseMap) {

        // MEMORY GUARD - ASSUME NO MAP EXISTS IF FINDING A MAP IS TOO MEMORY-EXPENSIVE.
        if (seenRecords.size() > 1500)
            return null;

        List<Cell> allEmptyCells = prepareCells(baseMap);

        // Shuffle to ensure randomization of the maps
        Collections.shuffle(allEmptyCells, this.seed);
        
        for (Cell cell : allEmptyCells) {
            GameMap newMap = baseMap.copy();

            // Don't extract cell with current cell directly! These are now different objects!
            Cell freshCell = newMap.getGrid().get(cell.getX().getInteger(), cell.getY());

            freshCell.setValue(-1);
            newMap.setnBombs(newMap.getnBombs() + 1); // Increment number of bombs

            Grid result = findSolution(seenRecords, newMap);
            if (result != null) return result;
        }
        return null;
    }
    private List<Cell> prepareCells(GameMap map) {
        List<Cell> allEmptyCells = map.getCellsWithoutBombs();
        // Don't add near the first click
        List<Cell> neighbours = map.getNeighbours(this.clickX, this.clickY);
        Cell clickedCell = map.getGrid().get(this.clickX, this.clickY);
        allEmptyCells.removeAll(neighbours);
        allEmptyCells.remove(clickedCell);

        return allEmptyCells;
    }

    /**
     * Generated a record of bombs present in the map given as input.
     * @param curMap
     * @return a BombsRecord object
     */
    private static BombsRecord obtainBombsRecord(GameMap curMap) {
        List<Cell> cellsWithBombs = curMap.getCellsWithBombs();
        Set<CellRecord> cellRecords = cellsWithBombs.stream()
                                                    .map(x -> new CellRecord(x.getX().getInteger(), x.getY()))
                                                    .collect(Collectors.toSet());

        return new BombsRecord(cellRecords);
    }
}
