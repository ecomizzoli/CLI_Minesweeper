package Model;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import Enums.CellStatus;
import Enums.GameMode;
import Exceptions.MapCreationException;
import Exceptions.MapUnsolvableException;
import Model.Custom_DS.Cell;

public class GameMapTest {
    
    static GameMap m1;

    @BeforeAll
    static void prepare() throws MapCreationException {
        m1 = new GameMap(4, 4, 3, GameMode.RANDOM_SAFE);
        m1.placeRandomly(GameMode.RANDOM_SAFE, 0, 0);
        m1.fillValues();
    }

    @Test
    void densityCheckRandomSuccess() {
        
        assertDoesNotThrow(() -> {
            GameMap map = new GameMap(4, 4, 15, GameMode.RANDOM);
        });
    }
    @Test
    void densityCheckRandomFails() {
        assertThrows(MapUnsolvableException.class,
        () -> {
            GameMap map = new GameMap(4, 4, 16, GameMode.RANDOM);
        });
    }
    @Test
    void densityCheckRandomSafeSuccess() {
        assertDoesNotThrow(() -> {
            GameMap map = new GameMap(4, 4, 7, GameMode.RANDOM_SAFE);
        });
    }
    @Test
    void densityCheckRandomSafeFails() {
        assertThrows(MapUnsolvableException.class,
        () -> {
            GameMap map = new GameMap(4, 4, 14, GameMode.RANDOM_SAFE);
        });
    }
    @Test
    void testCopy() {
        GameMap m2 = m1.copy();

        assertFalse(m1 == m2);
        assertFalse(m1.getGrid() == m2.getGrid());
        assertEquals(m1.getGrid(), m2.getGrid());
        
        assertTrue(m1.getnBombs() == m2.getnBombs());
    }

    @Test
    void compareToTest() throws MapCreationException {
        GameMap map1 = new GameMap(4, 4, 8, GameMode.RANDOM);
        GameMap map2 = new GameMap(4, 4, 2, GameMode.RANDOM_SAFE);
        map1.placeRandomly(GameMode.RANDOM, 1, 1);
        map2.placeRandomly(GameMode.RANDOM_SAFE, 2, 2);

        assertTrue(map1.compareTo(map2) == 6);
    }

    @Test
    void checkRandomPlacingRandom() throws MapCreationException {
        GameMap map1 = new GameMap(4, 4, 5, GameMode.RANDOM);
        map1.placeRandomly(GameMode.RANDOM, 1, 1);

        assertTrue(map1.countBombs() == 5);
    }
    @Test
    void checkRandomPlacingRandomSafe() throws MapCreationException {
        GameMap map1 = new GameMap(4, 4, 5, GameMode.RANDOM_SAFE);
        map1.placeRandomly(GameMode.RANDOM_SAFE, 1, 1);

        assertTrue(map1.countBombs() == 5);
        int numberOfBombs = GameMap.countBombs(map1.getNeighbours(1, 1));
        assertTrue(numberOfBombs == 0);
    }
    @Test
    void checkNoGuessMap() throws MapCreationException {
        GameMap map1 = new GameMap(4, 4, 5, GameMode.NO_GUESS);
        map1.findNoGuessMap(1, 1);

        assertTrue(map1.countBombs() == 5);
        int numberOfBombs = GameMap.countBombs(map1.getNeighbours(1, 1));
        assertTrue(numberOfBombs == 0);
    }

    @Test
    void checkFillValues() throws MapCreationException {

        /*
         * Due to the way the creation is done, assume that the x and y axis are inverted: to make it easier to read in the code.
         * 
         * ····     1221
         * ·BB· --> 2BB1
         * ·B··     2B31
         * ···x     111x
         */

        Cell[][] cellsBefore = new Cell[][] {
            new Cell[] {new Cell(0, 0, 0), new Cell(0, 1, 0), new Cell(0, 2, 0), new Cell(0, 3, 0)},
            new Cell[] {new Cell(1, 0, 0), new Cell(1, 1, -1), new Cell(1, 2, -1), new Cell(1, 3, 0)},
            new Cell[] {new Cell(2, 0, 0), new Cell(2, 1, -1), new Cell(2, 2, 0), new Cell(2, 3, 0)},
            new Cell[] {new Cell(3, 0, 0), new Cell(3, 1, 0), new Cell(3, 2, 0), new Cell(3, 3, 0)},
        };
        Cell[][] cellsAfter = new Cell[][] {
            new Cell[] {new Cell(0, 0, 1), new Cell(0, 1, 2), new Cell(0, 2, 2), new Cell(0, 3, 1)},
            new Cell[] {new Cell(1, 0, 2), new Cell(1, 1, -1), new Cell(1, 2, -1), new Cell(1, 3, 1)},
            new Cell[] {new Cell(2, 0, 2), new Cell(2, 1, -1), new Cell(2, 2, 3), new Cell(2, 3, 1)},
            new Cell[] {new Cell(3, 0, 1), new Cell(3, 1, 1), new Cell(3, 2, 1), new Cell(3, 3, 0)},
        };
        
        GameMap mapBefore = new GameMap(4, 4, 3, GameMode.RANDOM_SAFE);
        mapBefore.getGrid().setCells(cellsBefore);
        mapBefore.fillValues();

        GameMap mapAfter = new GameMap(4, 4, 3, GameMode.RANDOM_SAFE);
        mapAfter.getGrid().setCells(cellsAfter);

        assertEquals(mapBefore.getGrid(), mapAfter.getGrid());
    }

    @Test
    void checkGetCellsWithBombs() throws MapCreationException {
        List<Cell> cells = m1.getCellsWithBombs();

        assertTrue(cells.size() == 3);
        for (Cell cell : cells) {
            assertTrue(cell.getValue() == -1);
        }
    }
    @Test
    void checkGetCellsWithoutBombs() throws MapCreationException {
        List<Cell> cells = m1.getCellsWithoutBombs();

        assertTrue(cells.size() == 13);
        for (Cell cell : cells) {
            assertTrue(cell.getValue() != -1);
        }
    }
    @Test
    void checkCountBombs() {
        assertTrue(m1.countBombs() == 3);
    }
    @Test
    void checkCountBombsWithList() {
        List<Cell> cells = List.of(new Cell(0, 1, -1), new Cell(0, 1, 2), new Cell(0, 2, -1));
        assertTrue(GameMap.countBombs(cells) == 2);
    }
    @Test
    void checkGetNeighboursCenter() {
        List<Cell> neighbours = m1.getNeighbours(1, 1);

        assertTrue(neighbours.size() == 8);
    }
    @Test
    void checkGetNeighboursCorner() {
        List<Cell> neighbours = m1.getNeighbours(3, 3);

        assertTrue(neighbours.size() == 3);
    }

    @Test
    void checkHasExplodedTrue() throws MapCreationException {
        GameMap map = new GameMap(4, 4, 1, GameMode.RANDOM);
        map.getGrid().set(1, 1, new Cell(1, 1, -1));

        assertTrue(map.hasExploded(1, 1));
    }
    @Test
    void checkHasExplodedFalse() throws MapCreationException {
        GameMap map = new GameMap(4, 4, 1, GameMode.RANDOM);
        map.getGrid().set(1, 1, new Cell(1, 1, -1));

        assertFalse(map.hasExploded(0, 1));
    }

    @Test
    void checkFloodEntireMap() throws MapCreationException {

        /*
         * |B···|          |B1  |
         * |····|  -->     |11  |
         * |x···|          |    |
         * |····|          |    |
         */

        GameMap map = new GameMap(4, 4, 1, GameMode.RANDOM);
        Cell[][] cells = new Cell[][] {
            new Cell[] {new Cell(0, 0, -1), new Cell(0, 1, 1), new Cell(0, 2, 0), new Cell(0, 3, 0)},
            new Cell[] {new Cell(1, 0, 1), new Cell(1, 1, 1), new Cell(1, 2, 0), new Cell(1, 3, 0)},
            new Cell[] {new Cell(2, 0, 0), new Cell(2, 1, 0), new Cell(2, 2, 0), new Cell(2, 3, 0)},
            new Cell[] {new Cell(3, 0, 0), new Cell(3, 1, 0), new Cell(3, 2, 0), new Cell(3, 3, 0)}
        };

        map.getGrid().setCells(cells);
        map.flood(2, 0);

        List<Cell> touchedCells = map.getGrid().getFlatListOfCells();

        // Only the bomb must be hidden!
        assertEquals(
            List.of(map.getGrid().get(0, 0)), 
            touchedCells.stream()
                .filter(x -> x.getStatus() != CellStatus.VISIBLE)
                .toList()
            );
    }
    @Test
    void checkFloodStopped() throws MapCreationException {
        /*
         * |·BB·|          |·BB·|
         * |····|  -->     |1221|
         * |x···|          |    |
         */

        GameMap map = new GameMap(4, 4, 1, GameMode.RANDOM);
        Cell[][] cells = new Cell[][] {
            new Cell[] {new Cell(0, 0, 0), new Cell(0, 1, -1), new Cell(0, 2, -1), new Cell(0, 3, 0)},
            new Cell[] {new Cell(1, 0, 1), new Cell(1, 1, 2), new Cell(1, 2, 2), new Cell(1, 3, 1)},
            new Cell[] {new Cell(2, 0, 0), new Cell(2, 1, 0), new Cell(2, 2, 0), new Cell(2, 3, 0)},
            new Cell[] {new Cell(3, 0, 0), new Cell(3, 1, 0), new Cell(3, 2, 0), new Cell(3, 3, 0)}
        };
        
        map.getGrid().setCells(cells);
        map.flood(2, 0);

        List<Cell> touchedCells = map.getGrid().getFlatListOfCells();

        assertEquals(
            List.of(map.getGrid().get(0, 0), map.getGrid().get(0, 1), map.getGrid().get(0, 2), map.getGrid().get(0, 3)), 
            touchedCells.stream()
                .filter(x -> x.getStatus() != CellStatus.VISIBLE)
                .toList()
            );
    }
    @Test
    void checkFloodNotThrows() {
        assertDoesNotThrow(() -> m1.flood(5, 5));
    }
}
