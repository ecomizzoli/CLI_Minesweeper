package Model.Custom_DS;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import Enums.CellStatus;

public class CellTest {
    
    static Cell cell1;
    static Cell cell2;
    static Cell cell3;

    @BeforeAll
    static void prepareCommon() {
        cell1 = new Cell(3, 5);
        cell1.setStatus(CellStatus.FLAGGED);
        cell1.setValue(3);

        cell2 = new Cell(3, 5);
        cell2.setStatus(CellStatus.FLAGGED);
        cell2.setValue(3);

        cell3 = new Cell(4, 1);
        cell3.setStatus(CellStatus.FLAGGED);
        cell3.setValue(3);
    }

    @Test
    void equalCellsAreEqual() {
        assertEquals(cell1, cell2);
    }
    @Test
    void differentCellsAreUnequal() {
        assertNotEquals(cell2, cell3);
    }

    @Test
    void checkCopy() {
        Cell c = cell1.copy();
        assertEquals(cell1, c);
        assertFalse(c == cell1);
    }
}