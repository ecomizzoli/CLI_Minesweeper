package Controller;

import Enums.CellStatus;
import Enums.GameAction;
import Enums.GameMode;
import Interfaces.ControllerInterface;
import Model.Custom_DS.Cell;
import Model.Custom_DS.CharedInt;
import Model.GameMap;
import Model.Model;
import View.View;

public class Controller implements ControllerInterface {

    public static View VIEW = null;
    public static Model MODEL = null;
    public static int commandCount = 0;

    // Explicit exception variables needed for testing, so as not to stop the game by throwing them
    public static boolean rowIndexOutOfBounds = false;
    public static boolean columnIndexOutOfBounds = false;
    public static boolean rowNotInteger = false;
    public static boolean columnNotCharedInt = false;
    public static boolean flagOnVisibleCell = false;
    public static boolean unflagNotOnFlaggedCell = false;
    public static boolean flaggedMoreCellsThanBombs = false;
    public static boolean initNotFirst = false;
    public static boolean initAlreadyExecuted = false;
    public static boolean gameModeNotValid = false;
    public static boolean unknownCommand = false;
    public static boolean gameWon = false;
    public static boolean gameLost = false;
    public static boolean mapNotSolvable = false;
    public static boolean noCellOrTooManyCellsSpecified = false;

    public Controller(View view, Model model) {
        Controller.VIEW = view;
        Controller.MODEL = model;
    }

    @Override
    public void parseGameInput(String input) {

        if (!input.isEmpty()) {
            String[] inputArray = input.split(" ");

            try {

                switch (inputArray[0]) {
                    case "help":
                        System.out.println();
                        System.out.println("Here is a list of the available commands: ");
                        System.out.println("\"init\" - to make your first guess, specifying a sequence of capital letters for the row" +
                                "and a number for the column you would like to make your first guess on, separated by a whitespace respectively\n" +
                                " (e.g. init C 4, init AD 1, init AA 15, etc.)");
                        System.out.println("\"set\" - To reveal a cell, specify row and column as for \"init\".");
                        System.out.println("\"flag\" - to flag a cell, specifying row and column as for \"init\".");
                        System.out.println("\"unflag\"  - to unflag a cell, specifying row and column as for \"init\".");
                        System.out.println("\"quit\" - to quit the game.");
                        System.out.println();
                        break;
                    case "quit":
                        VIEW.youDied();
                        System.out.println("Thank you for playing Minesweeper!");
                        System.exit(0);
                        break;
                    case "flag":
                        setFlag(MODEL, input, commandCount);
                        break;
                    case "unflag":
                        removeFlag(MODEL, input, commandCount);
                        break;
                    case "set":
                        uncoverCell(MODEL, input, commandCount);
                        break;
                    case "init":
                        commandCount = initializeMap(MODEL, input, commandCount);
                        break;
                    default:
                        System.out.println("You entered an invalid command. Please reenter.");
                        System.out.println();
                        unknownCommand = true;
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                // Specified column is null or not a sequence of letters from A through Z
                System.out.println(e.getMessage() + ". Please reenter.");
                System.out.println();
                columnNotCharedInt = true;
            } catch (NumberFormatException e) {
                // Specified row is null or not an integer
                System.out.println("Value of row cannot be null or not be an integer. Please reenter.");
                System.out.println();
                rowNotInteger = true;
            }

            System.out.println("Please enter a command (press 'help' for assistance): ");
        }
    }

    @Override
    public GameMode parseGameModeInput(String input) {

        GameMode gameMode = null;

        if (!input.isEmpty()) {

            switch (input) {
                case "no guess":
                    gameMode = GameMode.NO_GUESS;
                    break;
                case "random":
                    gameMode = GameMode.RANDOM;
                    break;
                case "random safe":
                    gameMode = GameMode.RANDOM_SAFE;
                    break;
                default:
                    System.out.println("You entered an invalid game mode. Please reenter.");
                    System.out.println();
                    System.out.println("Please enter the game mode in which you want to play ('no guess', 'random'" +
                            " or 'random safe'):");
                    gameModeNotValid = true;
            }
        }
        return gameMode;
    }

    private boolean gameWon(GameMap mapAfterUncovering) {
        for (Cell cell : mapAfterUncovering.getCellsWithoutBombs()) {
            if (!cell.getStatus().equals(CellStatus.VISIBLE)) {
                return false;
            }
        }
        return true;
    }

    private static boolean checkMapValidity(GameMap map) {
        Cell[][] grid = map.getGrid().getCells();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j].getValue() != 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public int initializeMap(Model MODEL, String input, int commandCount) {
        String[] inputArray = input.split(" ");
        if (commandCount > 0) {
            System.out.println("You already made your first guess!");
            System.out.println();
            initAlreadyExecuted = true;
            return 0;
        }
        if (inputArray.length != 3) {
            VIEW.cellSpecificationError("make your first guess");
            System.out.println();
            noCellOrTooManyCellsSpecified = true;
        } else {
            CharedInt inputColumn = new CharedInt(inputArray[1]);
            if (inputColumn.getInteger() < 0 || inputColumn.getInteger() > MODEL.getGameMap().getGrid().getCells().length - 1) {
                VIEW.indexOutOfBoundsError("column");
                System.out.println();
                columnIndexOutOfBounds = true;
            } else if (Integer.parseInt(inputArray[2]) < 0 ||
                    Integer.parseInt(inputArray[2]) >= MODEL.getGameMap().getGrid().getCells()[0].length) {
                VIEW.indexOutOfBoundsError("row");
                System.out.println();
                rowIndexOutOfBounds = true;
            } else {
                MODEL.firstTouch(inputColumn.getInteger(), Integer.parseInt(inputArray[2]));
                MODEL.subsequentTouch(inputColumn.getInteger(), Integer.parseInt(inputArray[2]), GameAction.CLICK);
                if (!checkMapValidity(MODEL.getGameMap())) {
                    System.out.println();
                    System.out.println();
                    System.out.println("The map is not solvable with the position you want to start the game with. " +
                            "Please choose another position, another number of bombs, another game mode" +
                            " or try it with another map.");
                    mapNotSolvable = true;
                    System.exit(0);
                }
                System.out.println();
                System.out.println();
                commandCount++;
                return commandCount;
            }
        }
        return 0;
    }

    @Override
    public void uncoverCell(Model MODEL, String input, int commandCount) {
        String[] inputArray = input.split(" ");
        if (commandCount <= 0) {
            System.out.println("You need to make your first guess before performing any other operation!");
            System.out.println();
            initNotFirst = true;
            return;
        }
        if (inputArray.length != 3) {
            VIEW.cellSpecificationError("uncover");
            System.out.println();
            noCellOrTooManyCellsSpecified = true;
        } else {
            CharedInt inputColumn = new CharedInt(inputArray[1]);
            if (inputColumn.getInteger() < 0 || inputColumn.getInteger() > MODEL.getGameMap().getGrid().getCells().length - 1) {
                VIEW.indexOutOfBoundsError("column");
                System.out.println();
                columnIndexOutOfBounds = true;
            } else if (Integer.parseInt(inputArray[2]) < 0 ||
                    Integer.parseInt(inputArray[2]) >= MODEL.getGameMap().getGrid().getCells()[0].length) {
                VIEW.indexOutOfBoundsError("row");
                System.out.println();
                rowIndexOutOfBounds = true;
            } else {
                GameMap mapBeforeUncovering = MODEL.getGameMap();
                Cell curCell = mapBeforeUncovering.getGrid().get(inputColumn.getInteger(), Integer.parseInt(inputArray[2]));
                MODEL.subsequentTouch(inputColumn.getInteger(), Integer.parseInt(inputArray[2]), GameAction.CLICK);
                GameMap mapAfterUncovering = MODEL.getGameMap();
                System.out.println();
                System.out.println();
                if (curCell.getValue() == -1) {
                    gameLost = true;
                    mapAfterUncovering.setBomb(inputColumn.getInteger(), Integer.parseInt(inputArray[2]));
                    VIEW.printMap(mapAfterUncovering);
                    System.out.println();
                    System.out.println();
                    VIEW.youDied();
                    System.exit(0);
                }
                if (gameWon(mapAfterUncovering)) {
                    for (Cell cell : mapAfterUncovering.getCellsWithBombs()) {
                        mapAfterUncovering.setBomb(cell.getY(), cell.getX().getInteger());
                    }
                    VIEW.printMap(mapAfterUncovering);
                    VIEW.youWon();
                    gameWon = true;
                    System.exit(0);
                }
            }
        }
    }

    @Override
    public void setFlag(Model MODEL, String input, int commandCount) {
        String[] inputArray = input.split(" ");
        if (commandCount <= 0) {
            System.out.println("You need to make your first guess before performing any other operation!");
            System.out.println();
            initNotFirst = true;
            return;
        }
        if (inputArray.length != 3) {
            VIEW.cellSpecificationError("flag");
            noCellOrTooManyCellsSpecified = true;
        } else if (MODEL.getGameMap().getCellsFilteringFlags().size() + 1 > MODEL.getGameMap().getCellsWithBombs().size()) {
            System.out.println("You cannot flag more cells than there are bombs. Please retry.");
            System.out.println();
            flaggedMoreCellsThanBombs = true;
        } else {
            CharedInt inputColumn = new CharedInt(inputArray[1]);
            if (inputColumn.getInteger() < 0 || inputColumn.getInteger() > MODEL.getGameMap().getGrid().getCells().length - 1) {
                VIEW.indexOutOfBoundsError("column");
                System.out.println();
                columnIndexOutOfBounds = true;
            } else if (Integer.parseInt(inputArray[2]) < 0 ||
                    Integer.parseInt(inputArray[2]) >= MODEL.getGameMap().getGrid().getCells()[0].length) {
                VIEW.indexOutOfBoundsError("row");
                System.out.println();
                rowIndexOutOfBounds = true;
            } else {
                GameMap currentMap = MODEL.getGameMap();
                Cell cell = currentMap.getGrid().get(inputColumn.getInteger(), Integer.parseInt(inputArray[2]));
                if (cell.getStatus() == CellStatus.VISIBLE) {
                    System.out.println("You cannot flag a visible cell. Please retry.");
                    System.out.println();
                    flagOnVisibleCell = true;
                } else {
                    currentMap.setFlag(inputColumn.getInteger(), Integer.parseInt(inputArray[2]));
                    VIEW.printMap(currentMap);
                    System.out.println();
                    System.out.println();
                }
            }
        }
    }

    @Override
    public void removeFlag(Model MODEL, String input, int commandCount) {
        String[] inputArray = input.split(" ");
        if (commandCount <= 0) {
            System.out.println("You need to make your first guess before performing any other operation!");
            System.out.println();
            initNotFirst = true;
            return;
        }
        if (inputArray.length != 3) {
            VIEW.cellSpecificationError("unflag");
            System.out.println();
            noCellOrTooManyCellsSpecified = true;
        } else {
            CharedInt inputColumn = new CharedInt(inputArray[1]);
            if (inputColumn.getInteger() < 0 || inputColumn.getInteger() > MODEL.getGameMap().getGrid().getCells().length - 1) {
                VIEW.indexOutOfBoundsError("column");
                System.out.println();
                columnIndexOutOfBounds = true;
            } else if (Integer.parseInt(inputArray[2]) < 0 ||
                    Integer.parseInt(inputArray[2]) >= MODEL.getGameMap().getGrid().getCells()[0].length) {
                VIEW.indexOutOfBoundsError("row");
                System.out.println();
                rowIndexOutOfBounds = true;
            } else {
                GameMap currentMap = MODEL.getGameMap();
                Cell cell = currentMap.getGrid().get(inputColumn.getInteger(), Integer.parseInt(inputArray[2]));
                if (!(cell.getStatus() == CellStatus.FLAGGED)) {
                    System.out.println("You can only unflag a flagged cell. Please retry.");
                    System.out.println();
                    unflagNotOnFlaggedCell = true;
                } else {
                    currentMap.unsetFlag(inputColumn.getInteger(), Integer.parseInt(inputArray[2]));
                    VIEW.printMap(currentMap);
                    System.out.println();
                    System.out.println();
                }
            }
        }
    }

    public boolean getColumnIndexOutOfBounds() {
        return columnIndexOutOfBounds;
    }

    public boolean getRowIndexOutOfBounds() {
        return rowIndexOutOfBounds;
    }

    public boolean getRowNotInteger() {
        return rowNotInteger;
    }

    public boolean getColumnNotCharedInt() {
        return columnNotCharedInt;
    }

    public boolean getFlagOnVisibleCell() {
        return flagOnVisibleCell;
    }

    public boolean getUnflagNotOnFlaggedCell() {
        return unflagNotOnFlaggedCell;
    }

    public boolean getFlaggedMoreCellsThanBombs() {
        return flaggedMoreCellsThanBombs;
    }

    public boolean getInitNotFirst() {
        return initNotFirst;
    }

    public boolean getInitAlreadyExecuted() {
        return initAlreadyExecuted;
    }

    public boolean getGameModeNotValid() {
        return gameModeNotValid;
    }

    public boolean getUnknownCommand() {
        return unknownCommand;
    }

    public boolean getGameWon() {
        return gameWon;
    }

    public boolean getGameLost() {
        return gameLost;
    }

    public boolean getMapNotSolvable() {
        return mapNotSolvable;
    }

    public boolean getNoCellOrTooManyCellsSpecified() {
        return noCellOrTooManyCellsSpecified;
    }
}
