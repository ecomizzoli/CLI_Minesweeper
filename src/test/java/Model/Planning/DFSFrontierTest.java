package Model.Planning;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DFSFrontierTest {
    
    DFSFrontier<String> f1;

    @BeforeEach
    void prepareFrontier() {
        f1 = new DFSFrontier<>();
        f1.addAll(List.of("Law", "Economy"));
    }

    @Test
    void pollReturnsLast() {
        assertEquals("Economy", f1.poll());
    }
    @Test
    void containsTest() {
        assertTrue(f1.contains("Law"));
    }
    @Test
    void actuallyEmptyTest() {
        DFSFrontier<Integer> f2 = new DFSFrontier<>();
        assertTrue(f2.isEmpty());
    }
    @Test
    void notEmptyTest() {
        assertFalse(f1.isEmpty());
    }
    @Test
    void singleAddAtEndTest() {
        f1.add("Science");
        assertEquals("Science", f1.poll());
    }
    @Test
    void addAllAtEndTest() {
        f1.addAll(List.of("Science", "Arts"));
        assertEquals("Arts", f1.poll());
    }
}
