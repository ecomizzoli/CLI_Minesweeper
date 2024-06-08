package Main;
import Controller.Controller;
import Enums.GameMode;
import Exceptions.InadeguateSizeException;
import Exceptions.InsufficientBombsException;
import Exceptions.MapUnsolvableException;
import Model.Model;
import Model.GameMap;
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

        boolean invalidInput;

        do {
            Scanner scan = new Scanner(System.in);
            String option = scan.next();
            String command;

            invalidInput = false;

            switch (option) {
                case "1":
                    // TODO: Implement option 1
                    System.out.println("You chose option 1.\n");
                    MODEL.initializeMap(8, 8, 12, GameMode.NO_GUESS);
                    VIEW.printMap(MODEL.getGameMap());
                    System.out.println();
                    System.out.println();
                    while (true) {
                        System.out.println("Please enter a command (press 'help' for assistance) : ");
                        command = scan.nextLine();
                        CONTROLLER.parseInput(command);
                    }
                case "2":
                    // TODO: Implement option 2
                    System.out.println("You chose option 2.\n");
                    MODEL.initializeMap(16, 16, 48, GameMode.NO_GUESS);
                    VIEW.printMap(MODEL.getGameMap());
                    System.out.println();
                    System.out.println();
                    while (true) {
                        System.out.println("Please enter a command (press 'help' for assistance): ");
                        command = scan.nextLine();
                        CONTROLLER.parseInput(command);
                    }
                case "3":
                    // TODO: Implement option 3
                    System.out.println("You chose option 3.\n");
                    System.out.println("Please choose the number of vertical cells: ");
                    int vLength = scan.nextInt();
                    System.out.println("Please choose the number of horizontal cells: ");
                    int hLength = scan.nextInt();
                    System.out.println("Please choose the number of bombs: ");
                    int nBombs = scan.nextInt();
                    MODEL.initializeMap(vLength, hLength, nBombs, GameMode.NO_GUESS);
                    VIEW.printMap(MODEL.getGameMap());
                    System.out.println();
                    System.out.println();
                    while (true) {
                        System.out.println("Please enter a command (press 'help' for assistance): ");
                        command = scan.nextLine();
                        CONTROLLER.parseInput(command);
                    }
                case "4":
                    // TODO: Implement option 4
                    System.out.println("You chose option 4.\n");
                    while (true) {
                        System.out.println("Please enter a command (press 'help' for assistance): ");
                        command = scan.nextLine();
                        CONTROLLER.parseInput(command);
                    }
                case "5":
                    VIEW.printTutorial();
                    break;
                case "quit":
                    System.out.println("Thank you for playing Minesweeper!");
                    System.exit(0);
                default:
                    System.out.println("You entered an invalid option. Please type the desired option again:");
                    System.out.println();
                    invalidInput = true;
            }
        } while (invalidInput);

        // GameMap map = new GameMap(30, 16, 120, GameMode.NO_GUESS);
        // Add your part
        // VIEW.printMap(map);
    }
}
