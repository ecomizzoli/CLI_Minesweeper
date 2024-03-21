package Model;

import Model.Custom_DS.GameAction;

public interface ModelInterface {
    
    public void initializeMap(int hLength, int vLength, int nBombs);
    public void firstTouch(int clickX, int clickY);
    public void subsequentTouch(int clickX, int clickY, GameAction action);
}
