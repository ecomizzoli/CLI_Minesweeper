package Main;
import Controller.Controller;
import Enums.GameMode;
import Exceptions.InadeguateSizeException;
import Exceptions.InsufficientBombsException;
import Exceptions.MapUnsolvableException;
import Model.Model;
import Model.GameMap;
import View.View;

public class Main {
    
    public static final Controller CONTROLLER = new Controller();
    public static final Model MODEL = new Model();
    public static final View VIEW = new View();

    public static void main(String[] args) throws InadeguateSizeException, InsufficientBombsException, MapUnsolvableException {
        MODEL.initializeMap(30, 16, 120, GameMode.NO_GUESS); //ok
        // MODEL.initializeMap(30, 16, 80, GameMode.NO_GUESS); //heap dies
        MODEL.firstTouch(1, 2);

        System.out.println("Done:");
        System.out.println(MODEL.getGameMap().getGrid());

        GameMap map = new GameMap(30, 16, 120, GameMode.NO_GUESS);
        // Add your part
        VIEW.printMap(map);
    }
}
