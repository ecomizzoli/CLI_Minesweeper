package Model;

import java.util.List;
import java.util.Random;

import Enums.CellStatus;
import Enums.GameMode;
import Model.Custom_DS.Cell;
import Model.Custom_DS.GameMap;

public abstract class MapBuilder {

    public static GameMap placeBombs(GameMap map, GameMode mode, int clickX, int clickY) {
        
        Cell[][] cells = map.getCells();
        int hLength = cells.length;
        int vLength = cells[0].length;

        int nBombs = map.getnBombs();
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

        return map;
    }

    public static GameMap fillValues(GameMap map) {
        // TODO Suboptimal
        Cell[][] cells = map.getCells();

        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[0].length; j++) {

                // If bombs, nothing to do
                Cell curCell = cells[i][j];
                if (curCell.getValue() == -1)
                    continue;

                // Read clockwise
                List<Cell> neighbouringCells = getNeighbours(map, i, j);
                int totalBombs = countBombs(neighbouringCells);

                curCell.setValue(totalBombs);
            }
        }

        return map;
    }

    private static int countBombs(List<Cell> listOfCells) {
        return (int) listOfCells.stream()
            .filter(x -> x != null)
            .filter(x -> x.getValue() == -1)
            .count();
    }

    private static List<Cell> getNeighbours(GameMap map, int x, int y) {

        // Read clockwise
        return List.of(
            map.getSingleCell(x, y+1),
            map.getSingleCell(x+1, y+1),
            map.getSingleCell(x+1, y),
            map.getSingleCell(x+1, y-1),
            map.getSingleCell(x, y-1),
            map.getSingleCell(x-1, y-1),
            map.getSingleCell(x-1, y),
            map.getSingleCell(x-1, y+1)
        );
    }

    public static boolean hasExploded(GameMap map, int x, int y) {
        Cell clickedCell = map.getSingleCell(x, y);

        return clickedCell.getValue() == -1;
    }

    /**
     * Click is normal. No set/unset actions
     * @param map
     * @param clickX
     * @param clickY
     */
    public static void flood(GameMap map, int clickX, int clickY) {
        Cell cell = map.getSingleCell(clickX, clickY);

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
        flood(map, clickX - 1, clickY);
        flood(map, clickX, clickY - 1);
        flood(map, clickX + 1, clickY);
        flood(map, clickX, clickY + 1);
    }

    public static void setFlag(GameMap map, int clickX, int clickY) {
        Cell cell = map.getSingleCell(clickX, clickY);
        if (cell == null)
            throw new NullPointerException();

        if (cell.getStatus() == CellStatus.HIDDEN) {
            cell.setStatus(CellStatus.FLAGGED);
        }
    }
    public static void unsetFlag(GameMap map, int clickX, int clickY) {
        Cell cell = map.getSingleCell(clickX, clickY);
        if (cell == null)
            throw new NullPointerException();

        if (cell.getStatus() == CellStatus.FLAGGED) {
            cell.setStatus(CellStatus.HIDDEN);
        }
    }

    public static void solveNoGuessing(GameMap gameMap, int clickX, int clickY) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'solveNoGuessing'");
    }
}
