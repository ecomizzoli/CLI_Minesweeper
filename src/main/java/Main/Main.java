package Main;
import Controller.Controller;
import Enums.GameMode;
import Model.Model;
import View.View;

public class Main {
    
    public static final Controller CONTROLLER = new Controller();
    public static final Model MODEL = new Model();
    public static final View VIEW = new View();

    public static void main(String[] args) {
        MODEL.initializeMap(30, 16, 120, GameMode.NO_GUESS); //ok
        // MODEL.initializeMap(30, 16, 80, GameMode.NO_GUESS); //heap dies
        MODEL.firstTouch(1, 2);

        System.out.println("Done:");
        System.out.println(MODEL.getGameMap().getGrid());
    }
}
