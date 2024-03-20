package Model;

public class Cell {
    private int x;
    private CharedInt y;
    private int value;
    private boolean visible;

    
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public CharedInt getY() {
        return y;
    }
    public void setY(CharedInt y) {
        this.y = y;
    }
    public int getValue() {
        return value;
    }
    public void setValue(int value) {
        this.value = value;
    }
    public boolean isVisible() {
        return visible;
    }
    public void setVisible(boolean visible) {
        this.visible = visible;
    }


}
