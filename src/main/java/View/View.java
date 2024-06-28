package View;

import Enums.CellStatus;
import Interfaces.ViewInterface;
import Model.Custom_DS.Cell;
import Model.GameMap;
import Model.Grid;

public class View implements ViewInterface {

    @Override
    public void printMap(GameMap map) {
        Grid grid = map.getGrid();
        Cell[][] cells = grid.getCells();
        for (int i = 0; i < cells[0].length; i++) {
            printRow(cells, i);
        }
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'printMap'");
    }

    private void printRow(Cell[][] cells, int index) {

        if (index == 0) {
            // uppermost row

            // TODO: Exchange x and y coordinates

            System.out.printf("       %s   ", cells[0][0].getX().getString());
            for (int i = 1; i < cells.length; i++) {
                if (cells[i][0].getX().getString().length() == 1) {
                    System.out.printf("   %s   ", cells[i][0].getX().getString());
                } else {
                    System.out.printf("   %s  ", cells[i][0].getX().getString());
                }
            }
            System.out.println();
            System.out.print("    -------");
            for (int i = 0; i < cells.length - 1 ; i++) {
                System.out.print("-------");
            }
            System.out.println();
            if (!cells[0][index].getStatus().equals(CellStatus.HIDDEN)) {
                if (cells[0][index].getY() >= 10) {
                    if (cells[0][index].getStatus().equals(CellStatus.FLAGGED)) {
                        System.out.printf("%s    -  \uD83D\uDEA9 -", cells[0][index].getY());
                    } else if (cells[0][index].getStatus().equals(CellStatus.MINED)) {
                        System.out.printf("%s    -  \uD83D\uDCA3 -", cells[0][index].getY());
                    } else {
                        System.out.printf("%s    -  %s  -", cells[0][index].getY(), cells[0][index].getValue());
                    }
                } else {
                    if (cells[0][index].getStatus().equals(CellStatus.FLAGGED)) {
                        System.out.printf("%s   -  \uD83D\uDEA9 -", cells[0][index].getY());
                    } else if (cells[0][index].getStatus().equals(CellStatus.MINED)) {
                        System.out.printf("%s   -  \uD83D\uDCA3 -", cells[0][index].getY());
                    } else {
                        System.out.printf("%s   -  %s  -", cells[0][index].getY(), cells[0][index].getValue());
                    }
                }
            }
            else {
                if (cells[0][index].getY() >= 10) {
                    System.out.printf("%s  -     -", cells[0][index].getY());
                } else {
                    System.out.printf("%s   -     -", cells[0][index].getY());
                }
            }
            for (int i = 1; i < cells.length; i++) {
                if (!cells[i][index].getStatus().equals(CellStatus.HIDDEN)) {
                    if (cells[i][index].getStatus().equals(CellStatus.FLAGGED)) {
                        System.out.print("-  \uD83D\uDEA9 -");
                    } else if (cells[i][index].getStatus().equals(CellStatus.MINED)) {
                        System.out.print("-  \uD83D\uDCA3 -");
                    } else {
                        System.out.printf("-  %s  -", cells[i][index].getValue());
                    }
                } else {
                    System.out.print("-     -");
                }
            }
            System.out.println();
            System.out.print("    -------");
            for (int i = 0; i < cells.length - 1; i++) {
                System.out.print("-------");
            }
        } else {
            // row is not the first one and does therefore not contain the CharedInt x-values
            System.out.println();
            if (!cells[0][index].getStatus().equals(CellStatus.HIDDEN)) {
                if (cells[0][index].getStatus().equals(CellStatus.FLAGGED)) {
                    System.out.printf("%s   -  \uD83D\uDEA9 -", cells[0][index].getY());
                } else if (cells[0][index].getStatus().equals(CellStatus.MINED)) {
                    System.out.printf("%s   -  \uD83D\uDCA3 -", cells[0][index].getY());
                } else {
                    if (cells[0][index].getY() >= 10) {
                        System.out.printf("%s  -  %s  -", cells[0][index].getY(), cells[0][index].getValue());
                    } else {
                        System.out.printf("%s   -  %s  -", cells[0][index].getY(), cells[0][index].getValue());
                    }
                }
            }
            else {
                if (cells[0][index].getY() >= 10) {
                    System.out.printf("%s  -     -", cells[0][index].getY());
                } else {
                    System.out.printf("%s   -     -", cells[0][index].getY());
                }
            }
            for (int i = 1; i < cells.length; i++) {
                if (!cells[i][index].getStatus().equals(CellStatus.HIDDEN)) {
                    if (cells[i][index].getStatus().equals(CellStatus.FLAGGED)) {
                        System.out.print("-  \uD83D\uDEA9 -");
                    } else if (cells[i][index].getStatus().equals(CellStatus.MINED)) {
                        System.out.print("-  \uD83D\uDCA3 -");
                    } else {
                        System.out.printf("-  %s  -", cells[i][index].getValue());
                    }
                } else {
                    System.out.print("-     -");
                }
            }
            System.out.println();
            System.out.print("    -------");
            for (int i = 0; i < cells.length - 1; i++) {
                System.out.print("-------");
            }
        }
//        if (cell.getY() == 0 && cell.getX().getInteger() == 0) {
//            // Upper leftmost cell
//            for (int i = 0; i < cell; i++) {
//
//            }
//            System.out.printf("     %s  \n", cell.getY());
//            System.out.print("   -----\n");
//            System.out.printf("%s  - %s -\n", cell.getX().getString(), cell.getValue());
//            System.out.print("   -----");
//        } else if (cell.getY() == 0) {
//            // leftmost column
//            System.out.print("   -----\n");
//            System.out.printf("%s  - %s -\n", cell.getX().getString(), cell.getValue());
//            System.out.print("   -----");
//        } else if (cell.getX().getInteger() == 0){
//            // upper row
//            System.out.printf("  %s  \n", cell.getY());
//            System.out.print("-----\n");
//            System.out.printf("- %s -\n", cell.getValue());
//            System.out.print("-----");
//        }
    }

    @Override
    public void unsolvableError() {
        System.out.println("An unsolvable error has occurred. Please restart the game.");
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'unsolvableError'");
    }

    @Override
    public void youWon() {
        System.out.println();
        System.out.println();
        System.out.println("Congratulations! You won the game!");
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'youWon'");
    }

    @Override
    public void youDied() {
        System.out.println();
        System.out.println();
        System.out.println("You died!");
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'youDied'");
    }

    @Override
    public void isLoading() {
        System.out.println("Please wait while the game is loading!");
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'isLoading'");
    }

    @Override
    public void printError(String message) {
        System.out.println("Something went wrong! The following error occurred: " + message);
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'printError'");
    }

    @Override
    public void printMenu() {
        System.out.println("Welcome to the Minesweeper Game!");
        System.out.println();
        System.out.println("Please choose the desired option by typing the corresponding number (press 'quit' to quit the game): ");
        System.out.println();
        System.out.println("1: Play on an 8x8 cells map with 12 bombs");
        System.out.println("2: Play on a 16x16 cells map with 48 bombs");
        System.out.println("3: Play on a custom map (you choose the size and the number of bombs)");
        System.out.println("4: Play on a map in JSON format");
        System.out.println("5: Tutorial");
        System.out.println();
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'printMenu'");
    }

    @Override
    public void printTutorial() {
        // TODO: Refine tutorial
        System.out.print("""
                Minesweeper is a game where mines are hidden in a grid of squares.\s
                Safe squares have numbers telling you how many mines touch the square.\s
                You can use the number clues to solve the game by opening all of the safe squares.\s
                If you click on a mine you lose the game!""");

        System.out.print("""
                 Windows Minesweeper always makes the first click safe.\s
                You open squares with the 'uncover' command and put flags on mines with the 'flag' command.\s
                Typing the 'unflag' command removes your flag from that square.\s
                When you open a square that does not touch any mines, it will be empty and the adjacent squares\s
                will automatically open in all directions until reaching squares that contain numbers. \s
                A common strategy for starting games is to randomly uncover until you get a big opening with lots of numbers.
                """);
    }

    @Override
    public void unsolvableErrorAfterClick() {
        System.out.println("The map has become unsolvable after your last move. Neither of the player wins.");
        // TODO Auto-generated method stub
        // throw new UnsupportedOperationException("Unimplemented method 'unsolvableErrorAfterClick'");
    }

    @Override
    public void insufficientBombsError() {
        System.out.println("The number of bombs you entered is not sufficient. Please try again with a higher number of bombs.");
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'insufficientBombsError'");
    }

    @Override
    public void inadeguateSizeError() {
        System.out.println("The map you tried to create is of an inadeguate size. Please try again with a different size.");
        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'inadeguateSizeError'");
    }

    @Override
    public void indexOutOfBoundsError(String orientation) {
        System.out.println("The specified " + orientation + " is not within the boundaries of the map size. Please retry.");
    }

    @Override
    public void cellSpecificationError(String operation) {
        System.out.println("You did not specify a cell or entered too many cells to " + operation + ". Please retry.");
    }
}
