import java.util.Locale;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class AdventureGame {
    public enum Direction{
        NORTH,SOUTH,EAST,WEST,QUIT
    }
    public static void main(String[] args) {
        // Step 1: Declare and initialize Scanner object
        Scanner scanner = new Scanner(System.in);

        // Step 2: Display a welcome message and game objective
        //MISSING
        System.out.println("Welcome to the Ultimate Adventure Game!");
        System.out.println("You find yourself in a dark forest. Choose a direction to explore.");

        // Step 3: Present the first choice to the player
        //MISSING
        System.out.println("Enter a direction (NORTH, SOUTH, EAST, WEST) or type QUIT to exit:");
        // Step 4: Take the user's first choice input
        String choice1S = scanner.nextLine().toUpperCase();//MISSING
        Direction choice1=Direction.valueOf(choice1S);
        while (!choice1.equals(Direction.QUIT)) {
            switch (choice1) {
                case EAST:
                    System.out.println("You head east and find a peaceful river.");
                    break;
                case WEST:
                    break;
                case NORTH:
                    System.out.println("You head north and find a peaceful river.");
                    break;
                case SOUTH:
                    break;

                default:
                    System.out.println("Invalid input.");
                    break;

            }
            System.out.println("Try again!");
            choice1S = scanner.nextLine().toUpperCase();//MISSING
            choice1=Direction.valueOf(choice1S);
        }
        System.out.println("Thank you for playing! Your adventure ends here.");
                // Step 7: Close the Scanner
                scanner.close();
    }
}