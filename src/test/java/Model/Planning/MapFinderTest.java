package Model.Planning;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import static org.junit.jupiter.api.Timeout.ThreadMode.SEPARATE_THREAD;

import Enums.GameMode;
import Exceptions.MapCreationException;
import Model.GameMap;
import Model.Grid;
import Model.Custom_DS.Cell;

public class MapFinderTest {

    @Test
    void uniqueSolution() throws MapCreationException {
        GameMap m4x4Dense = create4x4DenseMap();
        
        MapFinder finder = new MapFinder(m4x4Dense, 2, 1);
        Grid foundGrid = finder.findSolution();
        assertTrue(foundGrid.softEquals(get4x4Solution()));
    }
    @Test
    void returnsASolution1() throws MapCreationException {
        GameMap map = new GameMap(8, 8, 20, GameMode.NO_GUESS);
        
        MapFinder finder = new MapFinder(map, 2, 1);
        assertNotNull(finder.findSolution());
    }
    @Test
    void returnsASolution2() throws MapCreationException {
        GameMap map = new GameMap(4, 5, 1, GameMode.NO_GUESS);
        
        MapFinder finder = new MapFinder(map, 0, 0);
        assertNotNull(finder.findSolution());
    }
    @Test
    void returnsSameSolutionIfGivenSameSeed() throws MapCreationException {
        // Put few bombs, so that final maps can be numerous
        GameMap map = new GameMap(5, 5, 3, GameMode.NO_GUESS);

        MapFinder finder = new MapFinder(map, 2, 2, 512);
        Grid grid = finder.findSolution();

        assertTrue(grid.softEquals(getSolutionWithPresetRandom()));
    }
    @Test
    @Timeout(value = 20, unit = TimeUnit.SECONDS, threadMode = SEPARATE_THREAD)
    void failsOnTooDenseMap() {
        /*
         * 
         * x·BB
         * ··BB
         * BBBB
         * BBBB
         */

        GameMap map = null;
        try {
            map = new GameMap(4, 4, 12, GameMode.NO_GUESS);
        } catch (MapCreationException e) {}

        MapFinder finder = new MapFinder(map, 0, 0, 1);
        Grid grid = finder.findSolution();
        assertNull(grid);
    }
    @Test
    @Timeout(value = 20, unit = TimeUnit.SECONDS, threadMode = SEPARATE_THREAD)
    void checkMemoryGuardForBiggerMaps() {
        /*
         * 
         */

        GameMap map = null;
        try {
            map = new GameMap(6, 5, 21, GameMode.NO_GUESS);
        } catch (MapCreationException e) {}

        MapFinder finder = new MapFinder(map, 2, 2, 1);
        Grid grid = finder.findSolution();
        assertNull(grid);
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

    private GameMap create4x4DenseMap() throws MapCreationException {
        GameMap map = new GameMap(4, 4, 7, GameMode.NO_GUESS);
        return map;
    }

    private Grid getSolutionWithPresetRandom() {
        Cell[][] cells = new Cell[][] {
            new Cell[] {new Cell(0, 0, 0), new Cell(0, 1, 0), new Cell(0, 2, 0), new Cell(0, 3, 0), new Cell(0, 4, 0)},
            new Cell[] {new Cell(1, 0, -1), new Cell(1, 1, 0), new Cell(1, 2, 0), new Cell(1, 3, 0), new Cell(1, 4, -1)},
            new Cell[] {new Cell(2, 0, 0), new Cell(2, 1, 0), new Cell(2, 2, 0), new Cell(2, 3, 0), new Cell(2, 4, -1)},
            new Cell[] {new Cell(3, 0, 0), new Cell(3, 1, 0), new Cell(3, 2, 0), new Cell(3, 3, 0), new Cell(3, 4, 0)},
            new Cell[] {new Cell(4, 0,0), new Cell(4, 1, 0), new Cell(4, 2, 0), new Cell(4, 3, 0), new Cell(4, 4, 0)},
        };

        Grid grid = new Grid(5, 5);
        grid.setCells(cells);
        return grid;
    }
}
