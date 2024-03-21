package Model;

import java.util.Random;

import Model.Custom_DS.Cell;
import Model.Custom_DS.GameMap;
import Model.Custom_DS.GameMode;

public abstract class MapBuilder {

    public static GameMap placeBombs(GameMap map, GameMode mode, int clickX, int clickY) {
        
        Cell[][] cells = map.getCells();
        int hLength = cells.length;
        int vLength = cells[0].length;

        int nBombs = map.getnBombs();
        Random rdm = new Random();

        while (nBombs > 0) {
            int newX = rdm.nextInt(hLength);
            int newY = rdm.nextInt(vLength);

            // Check if bombs is inside safe radius of first click
            if (mode != GameMode.RANDOM) {
                if (newX >= clickX - 1 && newX <= clickX + 1 &&
                    newY >= clickY - 1 && newY <= clickY + 1)
                    continue;
            }

            Cell cell = cells[newX][newY];
            if (cell.getValue() == -1) // If bombs already present
                continue;

            cell.setValue(-1);
            nBombs--;
        }

        return map;
    }
}
