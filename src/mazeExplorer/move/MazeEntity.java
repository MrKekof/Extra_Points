package mazeExplorer.move;

import mazeExplorer.enums.Entities;

public class MazeEntity {

    //shablon for 3 lvls
    private static final String[][] LEVELS = {
            //lvl 1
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

    private char[][] maze;//tekushaya karta v vide char matritsy
    private int currentLevel = 0;//indeks tekushego urovnya (0..2)
    private int positionOfPlayerI = 0;//koordinata igroka po stroke
    private int positionOfPlayerJ = 0;//koordinata igroka po stolbcu
    private int positionOfExitI = 0;//gde nahoditsya vyhod I
    private int positionOfExitJ = 0;//gde nahoditsya vyhod J
    private int steps = 0;//shagi na tekushem urovne
    private int totalSteps = 0;//vsego shagov za vsyu igru

    //constr loads first lvl
    public MazeEntity() {
        loadLevel(0);
    }

    //loads lvl by index
    public char[][] loadLevel(int levelIndex) {
        //border check index
        if (levelIndex < 0 || levelIndex >= LEVELS.length) {
            throw new IllegalArgumentException("Invalid level index: " + levelIndex);
        }
        this.currentLevel = levelIndex;
        this.steps = 0;//obnulyaem shagi urovnya
        return fillMaze(LEVELS[levelIndex]);
    }

    //restart of current lvl
    public void restartLevel() {
        this.totalSteps -= this.steps;//otnimaem shagi etoi popytki iz obshih
        loadLevel(currentLevel);
    }

    //full restart of the lvls
    public void resetGame() {
        this.totalSteps = 0;
        loadLevel(0);
    }

    //check if there is nextlvl
    public boolean hasNextLevel() {
        return currentLevel + 1 < LEVELS.length;
    }

    // starts next lvl if there is on
    public boolean nextLevel() {
        if (!hasNextLevel()) {
            return false;
        }
        loadLevel(currentLevel + 1);
        return true;
    }

    // converts shablons into arr of char
    private char[][] fillMaze(String[] rawMaze) {
        int rows = rawMaze.length;
        int cols = rawMaze[0].length();
        maze = new char[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                char cell = rawMaze[i].charAt(j);
                maze[i][j] = cell;
              //sets up if its player
                if (cell == Entities.PLAYER.getDefinitions()) {
                    setPositionOfPlayerI(i);
                    setPositionOfPlayerJ(j);
                }
                //sets up if it is 'E'
                if (cell == Entities.EXIT.getDefinitions()) {
                    setPositionOfExitI(i);
                    setPositionOfExitJ(j);
                }
            }
        }
        return maze;
    }

    //prints maze
    public void printMaze() {
        System.out.println("\n=== Level " + getLevelNumber() + " / " + getTotalLevels()
                + " | Steps: " + steps + " ===");
        for (char[] row : maze) {
            StringBuilder line = new StringBuilder(row.length * 2);
            for (int j = 0; j < row.length; j++) {
                line.append(row[j]);
                if (j + 1 < row.length) {
                    line.append(' ');//probel mejdu kletkami 4toby krasivo smotrelos
                }
            }
            System.out.println(line);
        }
    }

    //countin moves
    public void incrementSteps() {
        this.steps++;
        this.totalSteps++;
    }














    //getters and setters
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
