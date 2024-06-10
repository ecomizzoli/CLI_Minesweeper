package Model.Planning;

import java.util.Set;

/**
 * Record indicating only the positions of where the bombs are located.
 */
public record BombsRecord(Set<CellRecord> cells) {

    @Override
    public boolean equals(Object other) {
        if ( !(other instanceof BombsRecord)) return false;

        BombsRecord that = (BombsRecord) other;
        return this.cells.equals(that.cells);
    }
}
