package Main;
import Controller.Controller;
import Enums.GameMode;
import Exceptions.InadeguateSizeException;
import Exceptions.InsufficientBombsException;
import Exceptions.MapUnsolvableException;
import Model.Model;
import View.View;

import java.util.Scanner;

public class Main {

    public static final Model MODEL = new Model();
    public static final View VIEW = new View();
    public static final Controller CONTROLLER = new Controller(VIEW, MODEL);

    public static void main(String[] args) throws InadeguateSizeException, InsufficientBombsException, MapUnsolvableException {
        //MODEL.initializeMap(30, 16, 120, GameMode.NO_GUESS); //ok
        // MODEL.initializeMap(30, 16, 80, GameMode.NO_GUESS); //heap dies
        // MODEL.firstTouch(1, 2);

        // System.out.println("Done:");
        // System.out.println(MODEL.getGameMap().getGrid());

        VIEW.printMenu();

        do {
            Scanner scan = new Scanner(System.in);
            String option = scan.next();
            String command;
            GameMode gameMode = null;

            switch (option) {
                case "1":
                    // TODO: Implement option 1
                    System.out.println("You chose option 1 (8x8 grid with 12 bombs).\n");
                    System.out.println("Please enter the game mode in which you want to play ('no guess', 'random'" +
                            " or 'random safe'):");
                    while (gameMode == null) {
                        command = scan.nextLine();
                        gameMode = CONTROLLER.parseGameModeInput(command);
                    }
                    System.out.println();
                    System.out.println("Playing in game mode " + gameMode);
                    System.out.println();
                    MODEL.initializeMap(8, 8, 12, gameMode);
                    VIEW.printMap(MODEL.getGameMap());
                    System.out.println();
                    System.out.println();
                    System.out.println("Please enter a command (press 'help' for assistance): ");
                    while (true) {
                        command = scan.nextLine();
                        CONTROLLER.parseGameInput(command);
                    }
                case "2":
                    // TODO: Implement option 2
                    System.out.println("You chose option 2 (16x16 grid with 48 bombs).\n");
                    System.out.println("Please enter the game mode in which you want to play ('no guess', 'random'" +
                            " or 'random safe'):");
                    while (gameMode == null) {
                        command = scan.nextLine();
                        gameMode = CONTROLLER.parseGameModeInput(command);
                    }
                    System.out.println();
                    System.out.println("Playing in game mode " + gameMode);
                    System.out.println();
                    MODEL.initializeMap(16, 16, 48, gameMode);
                    VIEW.printMap(MODEL.getGameMap());
                    System.out.println();
                    System.out.println();
                    System.out.println("Please enter a command (press 'help' for assistance): ");
                    while (true) {
                        command = scan.nextLine();
                        CONTROLLER.parseGameInput(command);
                    }
                case "3":
                    // TODO: Implement option 3
                    System.out.println("You chose option 3 (custom map).\n");
                    System.out.println("Please choose the number of vertical cells: ");
                    int vLength = scan.nextInt();
                    System.out.println("Please choose the number of horizontal cells: ");
                    int hLength = scan.nextInt();
                    System.out.println("Please choose the number of bombs: ");
                    int nBombs = scan.nextInt();
                    System.out.println("Please enter the game mode in which you want to play ('no guess', 'random'" +
                            " or 'random safe'):");
                    while (gameMode == null) {
                        command = scan.nextLine();
                        gameMode = CONTROLLER.parseGameModeInput(command);
                    }
                    System.out.println();
                    System.out.println("Playing in game mode " + gameMode);
                    System.out.println();
                    MODEL.initializeMap(hLength, vLength, nBombs, gameMode);
                    VIEW.printMap(MODEL.getGameMap());
                    System.out.println();
                    System.out.println();
                    System.out.println("Please enter a command (press 'help' for assistance): ");
                    while (true) {
                        command = scan.nextLine();
                        CONTROLLER.parseGameInput(command);
                    }
                case "4":
                    // TODO: Implement option 4
                    System.out.println("You chose option 4 (map in JSON format).\n");
                    System.out.println("Please enter the game mode in which you want to play ('no guess', 'random'" +
                            " or 'random safe'):");
                    while (gameMode == null) {
                        command = scan.nextLine();
                        gameMode = CONTROLLER.parseGameModeInput(command);
                    }
                    System.out.println();
                    System.out.println("Playing in game mode " + gameMode);
                    System.out.println();
                    System.out.println("Please enter a command (press 'help' for assistance): ");
                    while (true) {
                        command = scan.nextLine();
                        CONTROLLER.parseGameInput(command);
                    }
                case "5":
                    VIEW.printTutorial();
                    System.out.println();
                    VIEW.printMenu();
                    break;
                case "quit":
                    System.out.println("Thank you for playing Minesweeper!");
                    System.exit(0);
                default:
                    System.out.println("You entered an invalid option. Please type the desired option again:");
                    System.out.println();
            }
        } while (true);

        // GameMap map = new GameMap(30, 16, 120, GameMode.NO_GUESS);
        // Add your part
        // VIEW.printMap(map);
    }
}
