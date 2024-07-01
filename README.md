READY!

# Introduction
## About

`CLI_Minesweeper` is a simple program that aims at reproducing the original Microsoft Minesweeper experience. In addition, an option to play a safer map, where no guesses are required at any stage of solving is available.

## Getting started - Installing

- Clone the repository.
- Select the main branch (if not already done).
- Compile writing \
`mvn install`\
  whilst in the root directory.

## Running
- To play, you need to run the (fat) jar present in the target directory. You can use \
`java -jar target/cli_minesweeper-1.0-launcher.jar`,\
whilst in the root directory.

# How to play

## Notice!
> **Inside the game you will get some information on the commands that you need to write. You will also be given some options.**

## Different games modes

- **Random**:
  - The most basic type of map. All bombs are placed randomly.
  - The first click can be unsafe. The 3x3 initial area could contain a bomb, or the initial cell itself could have a bomb.
- **Random safe**:
  - Safer version of random. All bombs are placed randomly, but the initial 3x3 area is safe of bombs.
  - Original implementation of Microsoft Minesweeper.
- **No guess**:
  - More complex map generation.
  - The initial 3x3 area is safe of bombs.
  - In this mode there are no maps in which the numbers on the cells make it impossible to find surely the location of a bomb; thus, the occasional need to guess in which cell the bomb is located is avoided.

## Commands

```
<command> <letter> \space <number>
e.g. init B 4
e.g. set F 4

- init: sets the location of the first bomb
- set: "uncovers" a cell. Thus, revels its contents (equivalent to left-click on MS Minesweeper).
- flag: puts a flag on the selected cell (assuming there is a bomb).
- unflag: removes a flag.
- quit: quits from the game ¯\_(ツ)_/¯

```

## How to play (novice zone)

### Basics
- Minesweeper is based on the assumption that every cell with a number indicates the number of bombs present in its 8 surrounding cells, like that:
```
· · ·        · B ·      B B B
· 3 ·     => B 3 ·  or  · 3 ·   or ...
· · ·        · · B      · · ·
```

- To solve the game, you need to set/uncover all the empty cells and flag all the cells with the bombs.
- To progress, there are two main strategies.

### Flagging:
- This can be done in a situation where the number of **hidden** cells corresponds to the number indicated on the cell.
- In this case, every hidden cell can be flagged.
- Example:
```
[0-9] -> visible cell
· -> hidden cell

0 1 ·           0 1 F
0 1 1   =flag=> 0 1 1
0 0 0           0 0 0

0 2 ·           0 2 F
0 3 ·   =flag=> 0 3 F
0 2 ·           0 2 F
```

### Setting/uncovering:
- This can be done in a situation where the number of **hidden and not-flagged** cells correspond to the number indicated on the cell.
- In this case, every **hidden and not-flagged** cell can be set/uncovered.
- Example:
```
F 2 0           F 2 0
F 2 0   =set=>  F 2 0
· 1 0           1 1 0
```

### More advanced techniques:
- There are also other situations in which you can flag certain cells. Can you find them?
- Hint: By looking at two close numbered cells, you can find where bombs are/aren't by looking at difference in the set of their neighbouring cells.
