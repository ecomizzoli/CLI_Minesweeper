package Interfaces;

import Enums.GameMode;

public interface ControllerInterface {
    
    public void parseGameInput(String input);
    public GameMode parseGameModeInput(String input);
}
