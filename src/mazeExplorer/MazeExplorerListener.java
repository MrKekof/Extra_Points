package mazeExplorer;

import mazeExplorer.enums.MoveDefinition;
import mazeExplorer.enums.MoveResult;
import mazeExplorer.move.MazeEntity;
import mazeExplorer.move.MoveLogic;
import mazeExplorer.move.MoveLogicImpl;

import java.util.Scanner;

public class MazeExplorerListener {

    private final Scanner sc;
    private final MazeEntity mazeEntity;
    private final MoveLogic moveLogic;
    private static MazeExplorerListener instance;

    public MazeExplorerListener(Scanner sc, MazeEntity mazeEntity) {
        this(sc, mazeEntity, new MoveLogicImpl(mazeEntity));
    }

    public MazeExplorerListener(Scanner sc, MazeEntity mazeEntity, MoveLogic moveLogic) {
        this.sc = sc;
        this.mazeEntity = mazeEntity;
        this.moveLogic = moveLogic;
    }

    public static MazeExplorerListener getInstance() {
        if (instance == null) {
            MazeEntity mazeEntity = new MazeEntity();
            instance = new MazeExplorerListener(new Scanner(System.in), mazeEntity, new MoveLogicImpl(mazeEntity));
        }
        return instance;
    }

    public void listen() {
        printBanner();
        printHelp();

        while (true) {
            mazeEntity.printMaze();
            System.out.print("\nMove (W/A/S/D, R-restart, H-help, Q-quit): ");
            if (!sc.hasNextLine()) {
                System.out.println("\nInput closed. Goodbye!");
                return;
            }

            String command = sc.nextLine().trim().toUpperCase();
            switch (command) {
                case "" -> System.out.println("Empty input. Use W, A, S, D to mazeExplorer.move.");
                case "Q" -> {
                    System.out.println("Thanks for playing Maze Explorer! Goodbye.");
                    return;
                }
                case "R" -> {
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

    private boolean handleMove(String command) {
        try {
            MoveDefinition definitionEnum = MoveDefinition.valueOf(command);
            MoveResult result = switch (definitionEnum) {
                case W -> moveLogic.up();
                case D -> moveLogic.right();
                case S -> moveLogic.down();
                case A -> moveLogic.left();
            };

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

    private boolean handleLevelComplete() {
        mazeEntity.printMaze();
        System.out.println("\nLevel " + mazeEntity.getLevelNumber()
                + " completed in " + mazeEntity.getSteps() + " steps!");

        if (mazeEntity.hasNextLevel()) {
            mazeEntity.nextLevel();
            System.out.println("Advancing to Level " + mazeEntity.getLevelNumber() + "...");
            return true;
        }

        System.out.println("\n==============================");
        System.out.println("   CONGRATULATIONS! YOU WIN!");
        System.out.println("   Total steps: " + mazeEntity.getTotalSteps());
        System.out.println("==============================");
        System.out.print("\nPlay again? (Y/N): ");

        if (!sc.hasNextLine()) {
            return false;
        }

        String answer = sc.nextLine().trim().toUpperCase();
        if ("Y".equals(answer) || "YES".equals(answer)) {
            mazeEntity.resetGame();
            System.out.println("Starting a new game...");
            return true;
        }
        System.out.println("Thanks for playing Maze Explorer!");
        return false;
    }

    private void printBanner() {
        System.out.println("==============================");
        System.out.println("        MAZE EXPLORER");
        System.out.println("==============================");
    }

    private void printHelp() {
        System.out.println("Legend:   P - Player | E - Exit | # - Wall | ' ' - Path");
        System.out.println("Controls: W (up), A (left), S (down), D (right)");
        System.out.println("Commands: R (restart level), H (help), Q (quit)");
    }
}
