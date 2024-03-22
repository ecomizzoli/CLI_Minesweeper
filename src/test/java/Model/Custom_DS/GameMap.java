// package Model.Custom_DS;

// public class GameMap {
//     private Cell[][] cells;
//     private final int nBombs;

//     // TODO Handle too many bombs
//     public GameMap(int hLength, int vLength, int nBombs) {
//         this.cells = new Cell[hLength][vLength];
//         for (int i = 0; i < this.cells.length; i++) {
//             for (int j = 0; j < this.cells[0].length; j++) {
//                 this.cells[i][j] = new Cell(i, j);
//             }
//         }
//         this.nBombs = nBombs;
//     }

//     public Cell[][] getCells() {
//         return cells;
//     }
//     public void setCells(Cell[][] cells) {
//         this.cells = cells;
//     }
//     public int getnBombs() {
//         return nBombs;
//     }
//     /**
//      * Returns value of cell given
//      * @param x coordinate
//      * @param y coordinate
//      * @return Cell
//      */
//     public Cell getSingleCell(int x, int y) {
//         if (x < 0 || x >= cells.length) return null;
//         if (y < 0 || y >= cells[0].length) return null;

//         return cells[x][y];
//     }
// }
