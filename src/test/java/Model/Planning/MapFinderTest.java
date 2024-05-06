package Model.Planning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import Enums.GameMode;
import Exceptions.MapUnsolvableException;
import Model.GameMap;
import Model.Grid;
import Model.Custom_DS.Cell;

public class MapFinderTest {
    
    @BeforeAll
    static void prepare() {

    }

    @Test
    void trivialTest() throws MapUnsolvableException {
        GameMap m1 = new GameMap(4, 4, 0, GameMode.NO_GUESS);
        MapFinder m1f = new MapFinder(m1, 1, 1);

        assertNotNull(m1f.findSolution());
    }
    @Test
    void uniqueSolution() throws MapUnsolvableException {
        GameMap m4x4Dense = create4x4DenseMap();
        
        MapFinder finder = new MapFinder(m4x4Dense, 2, 1);
        Grid foundGrid = finder.findSolution();
        assertTrue(foundGrid.valuesConformant(get4x4Solution()));
    }


    // ---------------------------------------------------------------

    /*
     * ····         BBBB
     * ····     ->  235B
     * ·x··           3B
     * ····           2B
     */

    private Grid get4x4Solution() {
        Cell[][] cells = new Cell[][] {
            new Cell[] {new Cell(0, 0, -1), new Cell(0, 1, -1), new Cell(0, 2, -1), new Cell(0, 3, -1)},
            new Cell[] {new Cell(1, 0, 0), new Cell(1, 1, 0), new Cell(1, 2, 0), new Cell(1, 3, -1)},
            new Cell[] {new Cell(2, 0, 0), new Cell(2, 1, 0), new Cell(2, 2, 0), new Cell(2, 3, -1)},
            new Cell[] {new Cell(3, 0, 0), new Cell(3, 1, 0), new Cell(3, 2, 0), new Cell(3, 3, -1)},
        };
        Grid grid = new Grid(4, 4);
        grid.setCells(cells);
        return grid;
    }

    private GameMap create4x4DenseMap() throws MapUnsolvableException {
        GameMap map = new GameMap(4, 4, 7, GameMode.NO_GUESS);
        return map;
    }
}
