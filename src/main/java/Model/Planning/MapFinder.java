package Model.Planning;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;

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
    private PriorityQueue<GameMap> frontier = new PriorityQueue<>();

    public MapFinder(GameMap map, int clickX, int clickY) {
        this.clickX = clickX;
        this.clickY = clickY;

        this.initialMap = map.copy();
        this.targetBombs = map.getnBombs();
        frontier.add(this.initialMap);
    }

    public Grid findSolution(Integer seed) {

        Set<GameMap> seenMaps = new HashSet<>();
        GameMap curMap;

        while (true) {
            curMap = this.frontier.poll();

            // Skip if map already seen
            if (seenMaps.contains(curMap)) continue;
            
            seenMaps.add(curMap);
            boolean solvable = AutoSolver.isAutoSolvable(curMap, this.clickX, this.clickY);

            // Not solvable with x bombs -> not solvable with even more bombs.
            if (solvable) {

                // TODO Manage with less and different bombs
                // If map with enough bombs is found
                if (curMap.countBombs() == this.targetBombs) {
                    return curMap.getGrid();
                }

                List<GameMap> newMaps = expandMap(curMap);
                frontier.addAll(newMaps);
            }
        }
    }

    public List<GameMap> expandMap(GameMap map) {
        List<Cell> allEmptyCells = map.getCellsWithoutBombs();
        // Will not add near the click side
        allEmptyCells.removeAll(map.getNeighbours(this.clickX, this.clickY));

        // For n-empty cells, create n-copies of the map where every map has a new bomb added.
        List<GameMap> newMaps = new LinkedList<>();
        for (Cell cell : allEmptyCells) {
            GameMap newMap = map.copy();

            // Don't extract cell with current cell directly! These are now different objects!
            Cell freshCell = newMap.getGrid().get(cell.getX().getInteger(), cell.getY());
            freshCell.setValue(-1);
            newMaps.add(newMap);
        }
        return newMaps;
    }
}
