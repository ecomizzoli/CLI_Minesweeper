package Main;
import Controller.Controller;
import Enums.GameMode;
import Exceptions.MapUnsolvableException;
import Model.Model;
import Model.GameMap;
import View.View;

public class Main {
    
    public static final Controller CONTROLLER = new Controller();
    public static final Model MODEL = new Model();
    public static final View VIEW = new View();

    public static void main(String[] args) throws MapUnsolvableException {
        GameMap map = new GameMap(8, 8, 12, GameMode.RANDOM_SAFE);
        // Add your part
        VIEW.printMap(map);
    }
}
