# About

`CLI_Minesweeper` is a simple program that aims at reproducing the original Microsoft Minesweeper experience. In addition, an option to play a safer map, where no guesses are required at any stage of solving is available.

# Getting started - Installing

- Clone the repository.
- Select the main branch (if not already done).
- Compile writing `mvn install` whilst in the root directory.

# Running
- To play, you need to run the (fat) jar present in the target directory. You can use `java -jar target/cli_minesweeper-1.0-launcher.jar`, whilst in the root directory.

# TODO - How to play
# Available game modes

The games currently supports three distinct modes:
| | Random | Random_Safe | No_Guess |
|-|-|-|-|
| Solvable | x | x | x |
| First press safe | | x | x |
| No guessing | | | x |