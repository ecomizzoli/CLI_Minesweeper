package Controller;

import Enums.CellStatus;
import Enums.GameAction;
import Enums.GameMode;
import Interfaces.ControllerInterface;
import Model.Custom_DS.CharedInt;
import Model.Model;
import View.View;
import Model.GameMap;
import Model.Custom_DS.Cell;

import java.util.Arrays;

public class Controller implements ControllerInterface {

    public static View VIEW = null;
    public static Model MODEL = null;
    public static int commandCount = 0;

    public Controller(View view, Model model) {
        Controller.VIEW = view;
        Controller.MODEL = model;
    }

    @Override
    public void parseGameInput(String input) {

        if (!input.isEmpty()) {
            String[] inputArray = input.split(" ");

            switch (inputArray[0]) {
                case "help":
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
                    if (inputArray.length != 3) {
                        VIEW.cellSpecificationError("flag");
                    } else {
                        if (MODEL.getGameMap().getCellsFilteringFlags().size() + 1 > MODEL.getGameMap().getCellsWithBombs().size()) {
                            System.out.println();
                            System.out.println("You cannot flag more cells than there are bombs.");
                            System.out.println();
                        }
                        else {
                            CharedInt inputRow = new CharedInt(inputArray[1]);
                            if (inputRow.getInteger() < 0 || inputRow.getInteger() > MODEL.getGameMap().getGrid().getCells().length) {
                                VIEW.indexOutOfBoundsError("row");
                            } else if (Integer.parseInt(inputArray[2]) < 0 ||
                                    Integer.parseInt(inputArray[2]) >= MODEL.getGameMap().getGrid().getCells()[0].length) {
                                VIEW.indexOutOfBoundsError("column");
                            } else {
                                GameMap currentMap = MODEL.getGameMap();
                                currentMap.setFlag(inputRow.getInteger(), Integer.parseInt(inputArray[2]));
                                VIEW.printMap(currentMap);
                                System.out.println();
                                System.out.println();
                            }
                        }
                    }
                    break;
                case "unflag":
                    if (inputArray.length != 3) {
                        VIEW.cellSpecificationError("unflag");
                    } else {
                        CharedInt inputRow = new CharedInt(inputArray[1]);
                        if (inputRow.getInteger() < 0 || inputRow.getInteger() > MODEL.getGameMap().getGrid().getCells().length) {
                            VIEW.indexOutOfBoundsError("row");
                        } else if (Integer.parseInt(inputArray[2]) < 0 ||
                                Integer.parseInt(inputArray[2]) >= MODEL.getGameMap().getGrid().getCells()[0].length) {
                            VIEW.indexOutOfBoundsError("column");
                        } else {
                            GameMap currentMap = MODEL.getGameMap();
                            currentMap.unsetFlag(inputRow.getInteger(), Integer.parseInt(inputArray[2]));
                            VIEW.printMap(currentMap);
                            System.out.println();
                            System.out.println();
                        }
                    }
                    break;
                case "set":
                    if (commandCount > 0) {
                        if (inputArray.length != 3) {
                            VIEW.cellSpecificationError("uncover");
                        } else {
                            CharedInt inputRow = new CharedInt(inputArray[1]);
                            if (inputRow.getInteger() < 0 || inputRow.getInteger() > MODEL.getGameMap().getGrid().getCells().length) {
                                VIEW.indexOutOfBoundsError("row");
                            } else if (Integer.parseInt(inputArray[2]) < 0 ||
                                    Integer.parseInt(inputArray[2]) >= MODEL.getGameMap().getGrid().getCells()[0].length) {
                                VIEW.indexOutOfBoundsError("column");
                            } else {
                                GameMap mapBeforeUncovering = MODEL.getGameMap();
                                Cell curCell = mapBeforeUncovering.getGrid().get(inputRow.getInteger(), Integer.parseInt(inputArray[2]));
                                MODEL.subsequentTouch(inputRow.getInteger(), Integer.parseInt(inputArray[2]), GameAction.CLICK);
                                GameMap mapAfterUncovering = MODEL.getGameMap();
                                System.out.println();
                                System.out.println();
                                if (curCell.getValue() == -1) {
                                    mapAfterUncovering.setBomb(inputRow.getInteger(), Integer.parseInt(inputArray[2]));
                                    VIEW.printMap(mapAfterUncovering);
                                    System.out.println();
                                    System.out.println();
                                    VIEW.youDied();
                                    System.exit(0);
                                }
                                if (gameWon(mapAfterUncovering)) {
                                    for (Cell cell: mapAfterUncovering.getCellsWithBombs()) {
                                        mapAfterUncovering.setBomb(cell.getY(), cell.getX().getInteger());
                                    }
                                    VIEW.printMap(mapAfterUncovering);
                                    VIEW.youWon();
                                    System.exit(0);
                                }
                            }
                        }
                    } else {
                        System.out.println("You need to make your first guess before uncovering further!");
                    }
                    break;
                case "init":
                    if (commandCount == 0) {
                        if (inputArray.length != 3) {
                            VIEW.cellSpecificationError("make your first guess");
                        } else {
                            CharedInt inputRow = new CharedInt(inputArray[1]);
                            if (inputRow.getInteger() < 0 || inputRow.getInteger() > MODEL.getGameMap().getGrid().getCells().length) {
                                VIEW.indexOutOfBoundsError("row");
                            } else if (Integer.parseInt(inputArray[2]) < 0 ||
                                    Integer.parseInt(inputArray[2]) >= MODEL.getGameMap().getGrid().getCells()[0].length) {
                                VIEW.indexOutOfBoundsError("column");
                            } else {
                                MODEL.firstTouch(inputRow.getInteger(), Integer.parseInt(inputArray[2]));
                                MODEL.subsequentTouch(inputRow.getInteger(), Integer.parseInt(inputArray[2]), GameAction.CLICK);
                                if (!checkMapValidity(MODEL.getGameMap())) {
                                    System.out.println();
                                    System.out.println();
                                    System.out.println("The map is not solvable with the position you want to start the game with. " +
                                            "Please choose another position, another number of bombs, another game mode" +
                                            " or try it with another map.");
                                    System.exit(0);
                                }
                                System.out.println();
                                System.out.println();
                            }
                            commandCount++;
                        }
                    } else {
                        System.out.println("You already made your first guess!");
                    }
                    break;
                default:
                    System.out.println("You entered an invalid command. Please reenter.");
            }

            System.out.println("Please enter a command (press 'help' for assistance): ");
        }

        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'parseInput'");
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

    private boolean checkMapValidity(GameMap map) {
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
    
}
