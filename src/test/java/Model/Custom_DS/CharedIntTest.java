package Model.Custom_DS;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class CharedIntTest {

    // Good cases

    @Test
    void goodOnFirst() {
        CharedInt c = new CharedInt(0);
        assertEquals("A", c.getString());
        assertEquals(0, c.getInteger());
    }

    @Test
    void goodBefore24() {
        CharedInt c = new CharedInt(9);
        assertEquals("J", c.getString());
    }

    @Test
    void goodWithAF() {
        CharedInt c = new CharedInt(31);
        assertEquals("AF", c.getString());
    }

    @Test
    void goodWithCX() {
        CharedInt c = new CharedInt(101);
        assertEquals("CX", c.getString());
    }

    // Bad cases

    @Test
    void mustFailWithNegativeNumber() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            CharedInt c = new CharedInt(-5);
        });
    }
}
