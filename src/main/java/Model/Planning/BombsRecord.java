package Model.Planning;

import java.util.Set;

public record BombsRecord(Set<CellRecord> cells) {

    @Override
    public boolean equals(Object other) {
        if ( !(other instanceof BombsRecord)) return false;

        BombsRecord that = (BombsRecord) other;
        return this.cells.equals(that.cells);
    }
}
