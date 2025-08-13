import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Scanner scanner = new Scanner(System.in);
        String continueCalculator="yes";

        while(continueCalculator.equals("yes")){
            System.out.println("Enter the first number: ");
            int number1 =scanner.nextInt();
            scanner.nextLine();
            int result=0;


            System.out.println("Enter the second number: ");
            int number2 = scanner.nextInt();
            scanner.nextLine();
            System.out.println("Choose an operation (+, -, *, /): ");
            String operation = scanner.nextLine();

            //char operation=operationIn.charAt(0);
            switch (operation){
                case "+": result=number1+number2;
                break;
                case "-": result=number1-number2;
                    break;
                default:
                    System.out.println("Invalid operations");
            }



            System.out.println("Do you want to perform another calculation? (yes/no):");
            continueCalculator=scanner.nextLine();
        }

        // Infinite loop to keep the calculator running until the user decides to quit
        // Prompt the user to enter two numbers
        // Prompt the user to choose an operation
        // Perform the selected operation using a switch statement
        // Display the result if the operation was valid
        // Ask the user if they want to perform another calculation
        //TODO


        // End the program
        System.out.println("Calculator session ended. Goodbye!");

        scanner.close();
    }
}