import mazeExplorer.MazeExplorerListener;
import mazeExplorer.move.MazeEntity;
import wheelOfFortune.WOFListener;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n====================================");
            System.out.println("     JAVA EXTRA-CREDIT PROJECTS");
            System.out.println("====================================");
            System.out.println("  1 - Wheel of Fortune");
            System.out.println("  2 - Maze Explorer");
            System.out.println("  Q - Quit");
            System.out.print("Select a game (1/2 or Q): ");

            if (!sc.hasNextLine()) {
                System.out.println("\nInput closed. Goodbye!");
                return;
            }

            String choice = sc.nextLine().trim().toUpperCase();
            switch (choice) {
                case "1" -> WOFListener.getInstance(sc).listen();
                case "2" -> new MazeExplorerListener(sc, new MazeEntity()).listen();
                case "Q" -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid option. Please choose 1, 2, 3, or Q.");
            }
        }
    }
}
