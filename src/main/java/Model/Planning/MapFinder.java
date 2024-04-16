package Model.Planning;

import Model.Custom_DS.Cell;

/**
 * Class that creates an AI/Planning-like problem to solve the task of finding a map where no guesses are required to solve the map.
 */
public abstract class MapFinder {
    
    public static Cell[][] solve(int hLength, int vLength, int clickX, int clickY, int nBombs) {
        Cell[][] densestMap = MapFinder.getDenseMap(hLength, vLength);

        return null;
    }

    private static Cell[][] getDenseMap(int hLength, int vLength) {
        Cell[][] cells = new Cell[hLength][vLength];

        for (Cell[] column : cells) {
            for (Cell cell : column) {
                cell.setValue(-1);
            }
        }

        return null;
        
    }
}
