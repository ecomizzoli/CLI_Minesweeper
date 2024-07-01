package Controller;

import Enums.GameMode;
import Exceptions.InadeguateSizeException;
import Exceptions.InsufficientBombsException;
import Exceptions.MapUnsolvableException;
import Model.Model;
import View.View;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Model.GameMap;
import Enums.CellStatus;
import Model.Custom_DS.Cell;

import static org.junit.jupiter.api.Assertions.*;

public class ControllerTest {

    public static final View VIEW = new View();
    public static final Model MODEL = new Model();
    public static final Controller CONTROLLER = new Controller(VIEW, MODEL);
    static GameMap m1;

    @BeforeEach
    void prepare() throws InadeguateSizeException, InsufficientBombsException, MapUnsolvableException {

        Cell[][] cells = new Cell[][] {
                new Cell[] {new Cell(0, 0, 0), new Cell(0, 1, -1), new Cell(0, 2, 0), new Cell(0, 3, 0), new Cell(0, 4, 0)},
                new Cell[] {new Cell(1, 0, -1), new Cell(1, 1, 0), new Cell(1, 2, -1), new Cell(1, 3, -1), new Cell(1, 4, 0)},
                new Cell[] {new Cell(2, 0, -1), new Cell(2, 1, 0), new Cell(2, 2, 0), new Cell(2, 3, 0), new Cell(2, 4, 0)},
                new Cell[] {new Cell(3, 0, -1), new Cell(3, 1, 0), new Cell(3, 2, 0), new Cell(3, 3, 0), new Cell(3, 4, 0)},
                new Cell[] {new Cell(4, 0, -1), new Cell(4, 1, 0), new Cell(4, 2, 0), new Cell(4, 3, 0), new Cell(4, 4, 0)},
                new Cell[] {new Cell(5, 0, 0), new Cell(5, 1, 0), new Cell(5, 2, 0), new Cell(5, 3, 0), new Cell(5, 4, -1)},
                new Cell[] {new Cell(6, 0, 0), new Cell(6, 1, 0), new Cell(6, 2, 0), new Cell(6, 3, 0), new Cell(6, 4, -1)},
        };

        m1 = new GameMap(7, 5, 9, GameMode.NO_GUESS);
        m1.getGrid().setCells(cells);
        m1.fillValues();
        MODEL.setGameMap(m1);
        VIEW.printMap(MODEL.getGameMap());
    }

    @Test
    void checkCorrectMapInitialization() {
        Cell cell;
        CellStatus status;

        for (int x = 0; x < MODEL.getGameMap().getGrid().getCells().length; x++) {
            for (int y = 0; y < MODEL.getGameMap().getGrid().getCells()[0].length; y++) {
                cell = MODEL.getGameMap().getGrid().get(x, y);
                status = cell.getStatus();
                assertEquals(status, CellStatus.HIDDEN);
            }
        }

        CONTROLLER.uncoverCell(MODEL, "set D 3", 1);

        for (int x = 2; x <= 6; x++) {
            for (int y = 1; y <= 3; y++) {
                cell = MODEL.getGameMap().getGrid().get(x, y);
                status = cell.getStatus();
                assertEquals(status, CellStatus.VISIBLE);
            }
        }

        for (int x = 5; x <= 6; x++) {
            cell = MODEL.getGameMap().getGrid().get(x, 0);
            status = cell.getStatus();
            assertEquals(status, CellStatus.VISIBLE);
        }

        for (int x = 2; x <= 4; x++) {
            cell = MODEL.getGameMap().getGrid().get(x, 4);
            status = cell.getStatus();
            assertEquals(status, CellStatus.VISIBLE);
        }

        for (int x = 0; x <= 1; x++) {
            for (int y = 0; y <= 4; y++) {
                cell = MODEL.getGameMap().getGrid().get(x, y);
                status = cell.getStatus();
                assertEquals(status, CellStatus.HIDDEN);
            }
        }

        for (int x = 2; x <= 4; x++) {
            cell = MODEL.getGameMap().getGrid().get(x, 0);
            status = cell.getStatus();
            assertEquals(status, CellStatus.HIDDEN);
        }

        for (int x = 5; x < 6; x++) {
            cell = MODEL.getGameMap().getGrid().get(x, 4);
            status = cell.getStatus();
            assertEquals(status, CellStatus.HIDDEN);
        }
    }

    @Test
    void checkFlagPositionOnA0() {
        CONTROLLER.setFlag(MODEL, "flag A 0", 1);
        Cell A0 = MODEL.getGameMap().getGrid().get(0,0);
        CellStatus status = A0.getStatus();
        assertEquals(status, CellStatus.FLAGGED);
    }

    @Test
    void checkFlagPositionOnA3() {
        CONTROLLER.setFlag(MODEL, "flag A 3", 1);
        Cell A3 = MODEL.getGameMap().getGrid().get(0,3);
        CellStatus status = A3.getStatus();
        assertEquals(status, CellStatus.FLAGGED);
    }

    @Test
    void checkFlagPositionErrorOnA5() {
        CONTROLLER.setFlag(MODEL, "flag A 5", 1);
        assertTrue(CONTROLLER.getRowIndexOutOfBounds());
    }

    @Test
    void checkFlagPositionErrorOnH2() {
        CONTROLLER.setFlag(MODEL, "flag H 2", 1);
        assertTrue(CONTROLLER.getColumnIndexOutOfBounds());
    }

    @Test
    void checkFlagOnVisibleCellError() {
        CONTROLLER.uncoverCell(MODEL, "set D 3", 1);
        CONTROLLER.setFlag(MODEL, "flag D 3", 2);
        assertTrue(CONTROLLER.getFlagOnVisibleCell());
    }

    @Test
    void checkUnflagOnVisibleCellError() {
        CONTROLLER.uncoverCell(MODEL, "set D 3", 1);
        CONTROLLER.removeFlag(MODEL, "unflag D 3", 2);
        assertTrue(CONTROLLER.getUnflagNotOnFlaggedCell());
    }

    @Test
    void checkUnflagOnHiddenCell() {
        CONTROLLER.uncoverCell(MODEL, "set D 3", 1);
        CONTROLLER.removeFlag(MODEL, "unflag A 1", 2);
        assertTrue(CONTROLLER.getUnflagNotOnFlaggedCell());
    }

    @Test
    void checkUnflagOnFlaggedCell() {
        CONTROLLER.uncoverCell(MODEL, "set D 3", 1);
        CONTROLLER.setFlag(MODEL, "flag C 0",2);
        Cell C0 = MODEL.getGameMap().getGrid().get(2,0);
        CellStatus status = C0.getStatus();
        assertEquals(status, CellStatus.FLAGGED);
        CONTROLLER.removeFlag(MODEL, "unflag C 0", 3);
        status = C0.getStatus();
        assertNotEquals(status, CellStatus.FLAGGED);
    }

    @Test
    void checkUncoverBeforeInit() {
        CONTROLLER.uncoverCell(MODEL, "flag D 4", 0);
        assertTrue(CONTROLLER.getInitNotFirst());
    }

    @Test
    void checkSetFlagBeforeInit() {
        CONTROLLER.setFlag(MODEL, "flag D 4", 0);
        assertTrue(CONTROLLER.getInitNotFirst());
    }

    @Test
    void checkRemoveFlagBeforeInit() {
        CONTROLLER.removeFlag(MODEL, "unflag D 4", 0);
        assertTrue(CONTROLLER.getInitNotFirst());
    }

    @Test
    void checkFlaggedMoreCellsThanBombs() {
        System.out.println(MODEL.getGameMap().countBombs());
        CONTROLLER.uncoverCell(MODEL, "set D 3", 1);
        CONTROLLER.setFlag(MODEL, "flag A 0", 2);
        CONTROLLER.setFlag(MODEL, "flag A 1", 3);
        CONTROLLER.setFlag(MODEL, "flag A 2", 4);
        CONTROLLER.setFlag(MODEL, "flag A 3", 5);
        CONTROLLER.setFlag(MODEL, "flag A 4", 6);
        CONTROLLER.setFlag(MODEL, "flag B 0", 7);
        CONTROLLER.setFlag(MODEL, "flag B 1", 8);
        CONTROLLER.setFlag(MODEL, "flag B 2", 9);
        CONTROLLER.setFlag(MODEL, "flag B 3", 10);
        assertFalse(CONTROLLER.getFlaggedMoreCellsThanBombs());
        CONTROLLER.setFlag(MODEL, "flag B 4", 11);
        assertTrue(CONTROLLER.getFlaggedMoreCellsThanBombs());
    }

    @Test
    void checkInitAlreadyExecuted() {
        CONTROLLER.initializeMap(MODEL, "init D 3", 0);
        CONTROLLER.setFlag(MODEL, "flag G 3", 1);
        CONTROLLER.initializeMap(MODEL, "init A 0", 2);
        assertTrue(CONTROLLER.getInitAlreadyExecuted());
    }

    @Test
    void checkRowNotInteger() {
        CONTROLLER.parseGameInput("init C something");
        assertTrue(CONTROLLER.getRowNotInteger());
    }

    @Test
    void checkColumnNotCharedInt() {
        CONTROLLER.parseGameInput("init something 3");
        assertTrue(CONTROLLER.getColumnNotCharedInt());
    }

    @Test
    void checkUnknownCommand() {
        CONTROLLER.parseGameInput("unknown A 4");
        assertTrue(CONTROLLER.getUnknownCommand());
    }

    @Test
    void checkInvalidGameMode() {
        CONTROLLER.parseGameModeInput("something");
        assertTrue(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("No guess");
        assertTrue(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("RANDOM");
        assertTrue(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("randomsafe");
        assertTrue(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("random_safe");
        assertTrue(CONTROLLER.getGameModeNotValid());
    }

    @Test
    void checkValidGameMode() {
        CONTROLLER.parseGameModeInput("no guess");
        assertFalse(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("random");
        assertFalse(CONTROLLER.getGameModeNotValid());

        CONTROLLER.parseGameModeInput("random safe");
        assertFalse(CONTROLLER.getGameModeNotValid());
    }

    @Test
    void checkNoCellSpecified() {
        CONTROLLER.initializeMap(MODEL, "init", 0);
        assertTrue(CONTROLLER.getNoCellOrTooManyCellsSpecified());
    }

    @Test
    void checkNoRowSpecified() {
        CONTROLLER.initializeMap(MODEL, "init B", 0);
        assertTrue(CONTROLLER.getNoCellOrTooManyCellsSpecified());
    }

    @Test
    void checkNoColumnSpecified() {
        CONTROLLER.initializeMap(MODEL, "init 3", 0);
        assertTrue(CONTROLLER.getNoCellOrTooManyCellsSpecified());
    }

    @Test
    void checkExceedingCellSpecification() {
        CONTROLLER.initializeMap(MODEL, "init D 3 2", 0);
        assertTrue(CONTROLLER.getNoCellOrTooManyCellsSpecified());
    }
}

