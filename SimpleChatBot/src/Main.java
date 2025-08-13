import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Please enter something: ");
        //String userInput=scanner.nextLine();
        String userInput ="what’s the weather like, weather";
        if(userInput.equalsIgnoreCase("hello") || userInput.equalsIgnoreCase("hi")) {
            System.out.println("Hello! How can I help you today?");

        }
        else if (userInput.equalsIgnoreCase("how are you") || userInput.equalsIgnoreCase("how's it going"))
        {
            System.out.println("I'm just a bot, but I'm here to help you!");
        }
        else if (userInput.equalsIgnoreCase("what’s the weather like, weather") )
        {
            System.out.println("I don’t have real-time weather data, but it's always sunny in the digital world!");
        }
        //bye, goodbye → "Goodbye! Have a great day!"
        else if (userInput.equalsIgnoreCase("bye") || userInput.equalsIgnoreCase("goodbye"))
        {
            System.out.println("Goodbye! Have a great day!");
        }
        else{System.out.println("I'm sorry, I don't understand that.");}
        scanner.close();
    }
}