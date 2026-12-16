package mazeExplorer;

import mazeExplorer.enums.MoveDefinition;
import mazeExplorer.enums.MoveResult;
import mazeExplorer.move.MazeEntity;
import mazeExplorer.move.MoveLogic;
import mazeExplorer.move.MoveLogicImpl;

import java.util.Scanner;

//Listener
public class MazeExplorerListener {

    private final Scanner sc;
    private final MazeEntity mazeEntity;
    private final MoveLogic moveLogic;
    private static MazeExplorerListener instance;//dlya singletona

    //constr
    public MazeExplorerListener(Scanner sc, MazeEntity mazeEntity) {
        this(sc, mazeEntity, new MoveLogicImpl(mazeEntity));
    }

    //full constr
    public MazeExplorerListener(Scanner sc, MazeEntity mazeEntity, MoveLogic moveLogic) {
        this.sc = sc;
        this.mazeEntity = mazeEntity;
        this.moveLogic = moveLogic;
    }

    //singleton
    public static MazeExplorerListener getInstance() {
        if (instance == null) {
            MazeEntity mazeEntity = new MazeEntity();
            instance = new MazeExplorerListener(new Scanner(System.in), mazeEntity, new MoveLogicImpl(mazeEntity));
        }
        return instance;
    }

    //listener of  maze explorer
    public void listen() {
        printBanner();
        printHelp();

        while (true) {
            mazeEntity.printMaze();//risuem kartu
            System.out.print("\nMove (W/A/S/D, R-restart, H-help, Q-quit): ");
            if (!sc.hasNextLine()) {
                System.out.println("\nInput closed. Goodbye!");
                return;
            }

            String command = sc.nextLine().trim().toUpperCase();
            switch (command) {
                case "" -> System.out.println("Empty input. Use W, A, S, D to mazeExplorer.move.");
                case "Q" -> {
                    System.out.println("U r leaving Maze Explorer");
                    return;
                }
                case "R" -> {
                    //restarts lvl
                    mazeEntity.restartLevel();
                    System.out.println("Level " + mazeEntity.getLevelNumber() + " restarted.");
                }
                case "H" -> printHelp();
                default -> {
                    if (!handleMove(command)) {
                        return;
                    }
                }
            }
        }
    }

    //handling if input WASD
    private boolean handleMove(String command) {
        try {
            //taking val of enums if its bred throw exception
            MoveDefinition definitionEnum = MoveDefinition.valueOf(command);
            MoveResult result = switch (definitionEnum) {
                case W -> moveLogic.up();
                case D -> moveLogic.right();
                case S -> moveLogic.down();
                case A -> moveLogic.left();
            };

            // switch that returns true or false and takes in val of enums
            return switch (result) {
                case MOVED -> {
                    System.out.println("Moved " + definitionEnum.getDefinition() + ".");

                    yield true;
                }
                case BLOCKED -> {
                    System.out.println("Blocked! You hit a wall.");
                    yield true;
                }
                case EXIT_REACHED -> handleLevelComplete();
            };
        } catch (IllegalArgumentException e) {
            System.out.println("Wrong input, try again. Use W/A/S/D, R, H, or Q.");
            return true;
        }
    }

    //asks if P reached E
    private boolean handleLevelComplete() {
        mazeEntity.printMaze();
        System.out.println("\nLevel " + mazeEntity.getLevelNumber()
                + " completed in " + mazeEntity.getSteps() + " steps!");

        //if thereis next lvl
        if (mazeEntity.hasNextLevel()) {
            mazeEntity.nextLevel();
            System.out.println("Advancing to Level " + mazeEntity.getLevelNumber() + "...");
            return true;
        }

        //if it was last lvl
        System.out.println("\n==============================");
        System.out.println("   CONGRATULATIONS! YOU WIN!");
        System.out.println("   Total steps: " + mazeEntity.getTotalSteps());
        System.out.println("==============================");
        System.out.print("\nPlay again? (Y/N): ");

        if (!sc.hasNextLine()) {
            return false;
        }

        String answer = sc.nextLine().trim().toUpperCase();
        //if Y resetin game
        if ("Y".equals(answer) || "YES".equals(answer)) {
            mazeEntity.resetGame();
            System.out.println("Starting a new game...");
            return true;
        }
        System.out.println("Thanks for playing Maze Explorer!");
        return false;
    }

    //banner of game
    private void printBanner() {
        System.out.println("==============================");
        System.out.println("        MAZE EXPLORER");
        System.out.println("==============================");
    }

    //basic help
    private void printHelp() {
        System.out.println("Legend:   P - Player | E - Exit | # - Wall | ' ' - Path");
        System.out.println("Controls: W (up), A (left), S (down), D (right)");
        System.out.println("Commands: R (restart level), H (help), Q (quit)");
    }
}
