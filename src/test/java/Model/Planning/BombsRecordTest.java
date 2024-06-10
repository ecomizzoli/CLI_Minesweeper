package Model.Planning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class BombsRecordTest {
    
    static BombsRecord br1;
    static BombsRecord br2;
    static BombsRecord br3;

    @BeforeAll
    static void prepare() {
        CellRecord[] arrayCells = new CellRecord[] {
            new CellRecord(0, 0),
            new CellRecord(1, 1), 
            new CellRecord(1, 0)
        };

        Set<CellRecord> cells1 = new HashSet<>();
        cells1.addAll(List.of(arrayCells));
        br1 = new BombsRecord(cells1);

        Set<CellRecord> cells2 = new HashSet<>();
        cells2.addAll(List.of(arrayCells[0], arrayCells[2], new CellRecord(1, 1)));
        br2 = new BombsRecord(cells2);

        Set<CellRecord> cells3 = new HashSet<>();
        cells3.addAll(List.of(arrayCells[0], arrayCells[1]));
        br3 = new BombsRecord(cells3);
    }

    @Test
    void testEqualWithSameSet() {
        assertTrue(br1.equals(br1));
    }
    @Test
    void testEqualWithSetsBuiltDifferently() {
        assertEquals(br1, br2);
    }
    @Test
    void testNotEqualWithDifferentSets() {
        assertNotEquals(br1, br3);
    }
}
