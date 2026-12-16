import mazeExplorer.MazeExplorerListener;
import mazeExplorer.move.MazeEntity;
import wheelOfFortune.WOFListener;

import java.util.Scanner;

public class Main {

     //main entrance in program
     public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in); //general sc for all inputs in console

        //beskone4nyi cikl glavnogo menu
        while (true){
            System.out.println("\n====================================");
            System.out.println("  1 - Wheel of Fortune");
            System.out.println("  2 - Maze Explorer");
            System.out.println("  Q - Quit");
            System.out.println("\n====================================");
            System.out.print("Select a game (1/2 or Q): ");

            //check if potok closed
            if (!sc.hasNextLine()) {
                System.out.println("\nInput closed. bye!");
                return;
            }

            String choice = sc.nextLine().trim().toUpperCase();
            switch (choice) {
                case "1" ->  WOFListener.getInstance(sc).listen();//zapusk wheel 4erez singleton
                case "2" -> new MazeExplorerListener(sc, new MazeEntity()).listen();//sozdaet novuyu igru labirint
                case "Q" -> {
                    System.out.println("Byebye!");
                    return;//vyhod iz programmy
                }
                default -> System.out.println("Invalid option. Please choose 1, 2, or Q.");
            }
        }
        
        
    }
}
