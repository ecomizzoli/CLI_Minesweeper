package Controller;

import Interfaces.ControllerInterface;
import View.View;

public class Controller implements ControllerInterface {

    public static final View VIEW = new View();

    @Override
    public void parseInput(String input) {

        switch (input) {
            case "help":
                System.out.println("Here is a list of the available commands: ");
                break;
            case "quit":
                VIEW.youDied();
                System.out.println("Thank you for playing Minesweeper!");
                System.exit(0);
                break;
            default:
                System.out.println("You entered an invalid command. Please reenter:");
        }

        // TODO Auto-generated method stub
        //throw new UnsupportedOperationException("Unimplemented method 'parseInput'");
    }
    
}
