package Interfaces;

import Enums.CellStatus;
import Model.Custom_DS.CharedInt;

public interface CellInterface {
    public CharedInt getX();
    public int getY();
    public int getValue();
    public CellStatus getStatus();
}
