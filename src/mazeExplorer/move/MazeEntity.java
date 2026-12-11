package mazeExplorer.move;

import mazeExplorer.enums.Entities;

public class MazeEntity {

    private static final String[][] LEVELS = {
            {
                    "##########",
                    "#P  #    #",
                    "# # # ## #",
                    "# #   #  #",
                    "# ##### ##",
                    "#     #  #",
                    "### # ## #",
                    "#   #    #",
                    "# #### #E#",
                    "##########"
            },


            {
                    "############",
                    "#P  #      #",
                    "### # #### #",
                    "#   # #  # #",
                    "# # # # ## #",
                    "# #   #    #",
                    "# # ###### #",
                    "# #  #   # #",
                    "# ###### #E#",
                    "############"
            },
            // Level 3
            {
                    "###############",
                    "#P  #     #   #",
                    "### # ### # # #",
                    "#   # #   # # #",
                    "# ### # ### # #",
                    "# #   # #   # #",
                    "# # ### # ### #",
                    "# # #   # #   #",
                    "# # # ### # ###",
                    "#   # #   #   #",
                    "##### # ##### #",
                    "#       #    E#",
                    "###############"
            }
    };

    private char[][] maze;
    private int currentLevel = 0;
    private int positionOfPlayerI = 0;
    private int positionOfPlayerJ = 0;
    private int positionOfExitI = 0;
    private int positionOfExitJ = 0;
    private int steps = 0;
    private int totalSteps = 0;

    public MazeEntity() {
        loadLevel(0);
    }

    public char[][] loadLevel(int levelIndex) {
        if (levelIndex < 0 || levelIndex >= LEVELS.length) {
            throw new IllegalArgumentException("Invalid level index: " + levelIndex);
        }
        this.currentLevel = levelIndex;
        this.steps = 0;
        return fillMaze(LEVELS[levelIndex]);
    }

    public void restartLevel() {
        this.totalSteps -= this.steps;
        loadLevel(currentLevel);
    }

    public void resetGame() {
        this.totalSteps = 0;
        loadLevel(0);
    }

    public boolean hasNextLevel() {
        return currentLevel + 1 < LEVELS.length;
    }

    public boolean nextLevel() {
        if (!hasNextLevel()) {
            return false;
        }
        loadLevel(currentLevel + 1);
        return true;
    }

    private char[][] fillMaze(String[] rawMaze) {
        int rows = rawMaze.length;
        int cols = rawMaze[0].length();
        maze = new char[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                char cell = rawMaze[i].charAt(j);
                maze[i][j] = cell;
                if (cell == Entities.PLAYER.getDefinitions()) {
                    setPositionOfPlayerI(i);
                    setPositionOfPlayerJ(j);
                }
                if (cell == Entities.EXIT.getDefinitions()) {
                    setPositionOfExitI(i);
                    setPositionOfExitJ(j);
                }
            }
        }
        return maze;
    }

    public void printMaze() {
        System.out.println("\n=== Level " + getLevelNumber() + " / " + getTotalLevels()
                + " | Steps: " + steps + " ===");
        for (char[] row : maze) {
            StringBuilder line = new StringBuilder(row.length * 2);
            for (int j = 0; j < row.length; j++) {
                line.append(row[j]);
                if (j + 1 < row.length) {
                    line.append(' ');
                }
            }
            System.out.println(line);
        }
    }

    public void incrementSteps() {
        this.steps++;
        this.totalSteps++;
    }














    public int getSteps() {
        return steps;
    }

    public int getTotalSteps() {
        return totalSteps;
    }

    public int getLevelNumber() {
        return currentLevel + 1;
    }

    public int getTotalLevels() {
        return LEVELS.length;
    }

    public int getRows() {
        return maze.length;
    }

    public int getCols() {
        return maze[0].length;
    }

    public int getPositionOfExitI() {
        return positionOfExitI;
    }

    public void setPositionOfExitI(int positionOfExitI) {
        this.positionOfExitI = positionOfExitI;
    }

    public int getPositionOfExitJ() {
        return positionOfExitJ;
    }

    public void setPositionOfExitJ(int positionOfExitJ) {
        this.positionOfExitJ = positionOfExitJ;
    }

    public char[][] getMaze() {
        return maze;
    }

    public void setMaze(char[][] maze) {
        this.maze = maze;
    }

    public int getPositionOfPlayerI() {
        return positionOfPlayerI;
    }

    public void setPositionOfPlayerI(int positionOfPlayerI) {
        this.positionOfPlayerI = positionOfPlayerI;
    }

    public int getPositionOfPlayerJ() {
        return positionOfPlayerJ;
    }

    public void setPositionOfPlayerJ(int positionOfPlayerJ) {
        this.positionOfPlayerJ = positionOfPlayerJ;
    }
}
