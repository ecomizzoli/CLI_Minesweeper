package Model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import Enums.CellStatus;
import Model.Custom_DS.Cell;

public class GridTest {
    
    static Grid g1;
    static Grid g10;


    @BeforeAll
    static void prepare() {
        g1 = new Grid(4, 4);

        Cell cell = new Cell(1, 2);
        cell.setValue(3);
        cell.setStatus(CellStatus.VISIBLE);
        g10 = new Grid(4, 4);
        g10.set(1, 2, cell);
    }

    @Test
    void testGetFails() {
        assertNull(g1.get(5, 5));
    }
    @Test
    void testSetFails() {
        assertFalse(g1.set(5, 5, new Cell(5, 5)));
    }

    @Test
    void equalsSuccess() {
        Grid g2 = new Grid(4, 4);
        assertTrue(g1.equals(g2));
    }
    @Test
    void equalsFailOnDifferentSize() {
        Grid g2 = new Grid(4, 5);
        assertFalse(g1.equals(g2));
    }
    @Test
    void equalsFailsOnAlteredCell() {
        Grid g2 = new Grid(4, 4);
        g2.get(1, 1).setStatus(CellStatus.VISIBLE);
        assertFalse(g1.equals(g2));
    }

    @Test
    void valuesConformantWorkOnActuallyEqual() {
        Grid g2 = new Grid(4, 4);
        assertTrue(g1.equals(g2));
    }
    @Test
    void valuesConformantWorkWithSameValues() {
        Cell cell = new Cell(1, 2);
        cell.setValue(3);
        cell.setStatus(CellStatus.FLAGGED); // Instead of VISIBLE like in g10
        Grid g3 = new Grid(4, 4);
        g3.set(1, 2, cell);

        assertTrue(g10.valuesConformant(g3));
    }
    @Test
    void valuesConformantFailOnDifferentValues() {
        Cell cell = new Cell(1, 2);
        cell.setValue(0); // Value different!
        cell.setStatus(CellStatus.VISIBLE);
        Grid g3 = new Grid(4, 4);
        g3.set(1, 2, cell);

        assertFalse(g10.valuesConformant(g3));
    }

    @Test
    void testCopy() {
        Grid g2 = g1.copy();
        
        assertFalse(g1 == g2);
        
        Cell[][] cells1 = g1.getCells();
        Cell[][] cells2 = g2.getCells();
        for (int i = 0; i < cells2.length; i++) {
            for (int j = 0; j < cells2[0].length; j++) {

                assertFalse(cells1[i][j] == cells2[i][j]);
                assertEquals(cells1[i][j], cells2[i][j]);
            }
        }
    }
}
