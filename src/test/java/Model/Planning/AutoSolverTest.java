package Model.Planning;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import Enums.GameMode;
import Exceptions.MapUnsolvableException;
import Model.GameMap;
import Model.Custom_DS.Cell;

public class AutoSolverTest {
    
    static GameMap m1;
    static GameMap m2;
    static GameMap m3;
    static GameMap m4;

    @BeforeAll
    static void prepare() throws MapUnsolvableException {
        m1 = new GameMap(4, 4, 0, GameMode.NO_GUESS);
        m1.findNoGuessMap(1, 1);

        /*
         * ··BB         12BB
         * B···         B222
         * ····     ->  11
         * x···
         * 
         * 3 bombs here! (others 4)
         */

        m2 = new GameMap(4, 4, 3, GameMode.NO_GUESS);
        Cell[][] cells2 = new Cell[][] {
            new Cell[] {new Cell(0, 0, 0), new Cell(0, 1, 0), new Cell(0, 2, -1), new Cell(0, 3, -1)},
            new Cell[] {new Cell(1, 0, -1), new Cell(1, 1, 0), new Cell(1, 2, 0), new Cell(1, 3, 0)},
            new Cell[] {new Cell(2, 0, 0), new Cell(2, 1, 0), new Cell(2, 2, 0), new Cell(2, 3, 0)},
            new Cell[] {new Cell(3, 0, 0), new Cell(3, 1, 0), new Cell(3, 2, 0), new Cell(3, 3, 0)},
        };
        m2.getGrid().setCells(cells2);

        /*
         * BB··         BB2·
         * 223B         223B    
         *   2B     -->   2B    
         *   1·           1·
         * 
         * This can be solved if you know number of bombs is 4.
         * After finding the bombs on the left, seeing the 2 above the 3, you know that you can place the bottom-right bomb. And then the rest.
         * Such assumption is not implied by the two rules of the autoSolver.
         */
        m3 = new GameMap(4, 4, 4, GameMode.NO_GUESS);
        Cell[][] cells3 = new Cell[][] {
            new Cell[] {new Cell(0, 0, -1), new Cell(0, 1, -1), new Cell(0, 2, 0), new Cell(0, 3, 0)},
            new Cell[] {new Cell(1, 0, 0), new Cell(1, 1, 0), new Cell(1, 2, 0), new Cell(1, 3, -1)},
            new Cell[] {new Cell(2, 0, 0), new Cell(2, 1, 0), new Cell(2, 2, 0), new Cell(2, 3, -1)},
            new Cell[] {new Cell(3, 0, 0), new Cell(3, 1, 0), new Cell(3, 2, 0), new Cell(3, 3, 0)},
        };
        m3.getGrid().setCells(cells3);

        /*
        * ·B·B
        * 12·B     not auto-solvable
        *  1B·
        *  1··
        */
        m4 = new GameMap(4, 4, 4, GameMode.NO_GUESS);
        Cell[][] cells4 = new Cell[][] {
            new Cell[] {new Cell(0, 0, 0), new Cell(0, 1, -1), new Cell(0, 2, 0), new Cell(0, 3, -1)},
            new Cell[] {new Cell(1, 0, 0), new Cell(1, 1, 0), new Cell(1, 2, 0), new Cell(1, 3, -1)},
            new Cell[] {new Cell(2, 0, 0), new Cell(2, 1, 0), new Cell(2, 2, -1), new Cell(2, 3, 0)},
            new Cell[] {new Cell(3, 0, 0), new Cell(3, 1, 0), new Cell(3, 2, 0), new Cell(3, 3, 0)},
        };
        m4.getGrid().setCells(cells4);
    }
    
    @Test
    void noBombsTrivial() {
        assertTrue(AutoSolver.isAutoSolvable(m1, 1, 1));
    }
    @Test
    void solvable1() {
        assertTrue(AutoSolver.isAutoSolvable(m2, 3, 0));
    }
    @Test
    void unsolvableByCurrentRules() {
        assertFalse(AutoSolver.isAutoSolvable(m3, 3, 0));
    }
    @Test
    void reallyUnsolvable() {
        assertFalse(AutoSolver.isAutoSolvable(m4, 3, 0));
    }
}
