package Model;

import java.util.Random;

import Model.Custom_DS.Cell;

public abstract class MapBuilder {

    public Cell[][] getVanillaMap(int hLength, int vLength, int nBombs, int clickX, int clickY) {

        Cell[][] cells = new Cell[hLength][vLength];

        int genX;
        int genY;
        while (nBombs > 0) {
            Random rnd = new Random();

            genX = rnd.nextInt(hLength);
            genY = rnd.nextInt(vLength);

            // If generated inside the starting box, redo
            if (genX > clickX - 1 && genX < clickX + 1 &&
                genY > clickY - 1 && genY < clickY + 1)
                continue;

            cells[genX][genY];
        }
    }
}
