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
    private DFSFrontier<GameMap> frontier = new DFSFrontier<>();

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

    // OLD
    // public Grid findSolution() {

    //     Set<BombsRecord> seenRecords = new HashSet<>();
    //     GameMap curMap;
    //     int max = 0;

    //     while (true) {
    //         curMap = this.frontier.poll();

    //         max = Math.max(max, this.frontier.size());

    //         if (curMap == null) break;  // No more maps

    //         // Skip if map already seen
    //         BombsRecord record = obtainBombsRecord(curMap);
    //         if (seenRecords.contains(record)) continue;
    //         seenRecords.add(record);

    //         boolean solvable = AutoSolver.isAutoSolvable(curMap, this.clickX, this.clickY);

    //         // Not solvable with x bombs => not solvable with even more bombs.
    //         // (don't expand current map, i.e. branch terminates here)
    //         if (!solvable) continue;

    //         // If reached required bombs -> return grid
    //         if (curMap.countBombs() == this.targetBombs) {
    //             System.out.println("DEBUG - Biggest frontier bombs records: " + max);
    //             return curMap.getGrid();
    //         }

    //         // Otherwise expand, and shuffle
    //         List<GameMap> newMaps = expandMap(curMap);
    //         Collections.shuffle(newMaps, this.seed);
    //         this.frontier.addAll(newMaps);
    //     }
    //     return null;
    // }

    // /**
    //  * Given the map as input, it generates n new maps, where n is the number of cells without a bomb and not in the 3x3 of the first click.
    //  * Every generated map has the same bombs as the original map plus one bomb in one of those cells. The generated maps are different one from the other.
    //  * @param map from which to start
    //  * @return a list of expanded maps
    //  */
    // private List<GameMap> expandMap(GameMap map) {
    //     List<Cell> allEmptyCells = map.getCellsWithoutBombs();
    //     // Don't add near the first click
    //     allEmptyCells.removeAll(map.getNeighbours(this.clickX, this.clickY));

    //     // For n-empty cells, create n-copies of the map where every map has a new bomb added.
    //     List<GameMap> newMaps = new LinkedList<>();
    //     for (Cell cell : allEmptyCells) {
    //         GameMap newMap = map.copy();

    //         // Don't extract cell with current cell directly! These are now different objects!
    //         Cell freshCell = newMap.getGrid().get(cell.getX().getInteger(), cell.getY());
    //         freshCell.setValue(-1);
    //         newMap.setnBombs(newMap.getnBombs() + 1); // Increment number of bombs
    //         newMaps.add(newMap);
    //     }
    //     return newMaps;
    // }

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
