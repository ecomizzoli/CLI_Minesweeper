package Model.Planning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class CellRecordTest {
    
    static CellRecord cr1;
    static CellRecord cr2;
    static CellRecord cr3;

    @BeforeAll
    static void prepare() {
        cr1 = new CellRecord(0, 0);
        cr2 = new CellRecord(0, 0);
        cr3 = new CellRecord(1, 2);
    }
    @Test
    void testEqualsWithSameObject() {
        assertTrue(cr1.equals(cr1));
    }
    @Test
    void testEqualsWithDifferentObjects() {
        assertEquals(cr1, cr2);
    }
    @Test
    void testNotEqualsWithDifferentObjects() {
        assertNotEquals(cr1, cr3);
    }
}
