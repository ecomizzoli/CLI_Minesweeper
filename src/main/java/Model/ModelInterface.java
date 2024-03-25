package Model;

import Model.Custom_DS.GameAction;
import Model.Custom_DS.GameMode;

public interface ModelInterface {
    
    public void initializeMap(int hLength, int vLength, int nBombs, GameMode mode);
    public void firstTouch(int clickX, int clickY);
    public void subsequentTouch(int clickX, int clickY, GameAction action);
}
