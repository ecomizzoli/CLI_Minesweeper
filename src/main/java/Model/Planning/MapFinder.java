package Model.Planning;

import Model.GameMap;
import Model.Grid;
import Model.Custom_DS.Cell;

/**
 * Class that creates an AI/Planning-like problem to solve the task of finding a map where no guesses are required to solve the map.
 */
public class MapFinder {
    
    private Grid initialState;
    private int clickX, clickY;

    public MapFinder(GameMap map, int clickX, int clickY) {
        this.clickX = clickX;
        this.clickY = clickY;

        Grid startGrid = map.getGrid();
        startGrid = startGrid.copy();
//        startGrid = fillMap(startGrid);
//        startGrid = makeStartSafe(startGrid, this.clickX, this.clickY);
        this.initialState = startGrid;
    }

    public Grid findSolution(Integer seed) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findSolution'");
    }
//    private Grid fillMap(Grid startGrid) {
//        Cell[][] cells = startGrid.getCells();
//
//        for (int i = 0; i < cells.length; i++) {
//            for (int j = 0; j < cells[0].length; j++) {
//                cells[i][j].setValue(-1);
//            }
//        }
//    }
//    private Grid makeStartSafe(Grid startGrid, int x, int y) {
//
//    }
}
