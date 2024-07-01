package Interfaces;

import Enums.GameMode;
import Model.Model;

public interface ControllerInterface {
    
    public void parseGameInput(String input);
    public GameMode parseGameModeInput(String input);
    public int initializeMap(Model MODEL, String input, int commandCount);
    public void uncoverCell(Model MODEL, String input, int commandCount);
    public void setFlag(Model MODEL, String input, int commandCount);
    public void removeFlag(Model MODEL, String input, int commandCount);
}
