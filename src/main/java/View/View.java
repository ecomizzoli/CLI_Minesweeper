package View;

import Interfaces.ViewInterface;
import Model.Custom_DS.Cell;
import Model.GameMap;
import Model.Grid;

public class View implements ViewInterface {

    @Override
    public void printMap(GameMap map) {
        Grid grid = map.getGrid();
        Cell[][] cells = grid.getCells();
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[i].length; j++) {
                printCell(cells[i][j]);
            }
        }
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'printMap'");
    }

    private void printCell(Cell cell) {
        System.out.print("-----\n");
        System.out.print("-   -\n");
        System.out.print("-----");
    }

    @Override
    public void unsolvableError() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'unsolvableError'");
    }

    @Override
    public void youWon() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'youWon'");
    }

    @Override
    public void youDied() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'youDied'");
    }

    @Override
    public void isLoading() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'isLoading'");
    }

    @Override
    public void printError(String message) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'printError'");
    }

    @Override
    public void printMenu() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'printMenu'");
    }
}
