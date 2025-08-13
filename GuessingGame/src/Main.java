import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Please think of number between 1 to 100");
        String choice ;
        int min=1;
        int max=100;
        int guessNumber;//=(min+max)/2;
        Scanner scanner=new Scanner(System.in);
        do {

            guessNumber=(min+max)/2;
            System.out.println("I guess the number is: "+guessNumber);
            display();
            choice=scanner.nextLine();
            switch(choice){
                case "h":
                    System.out.println("Choose h");
                    min=guessNumber+1;
                    break;
                case "l":
                    System.out.println("Choose l");
                    max=guessNumber-1;
                    break;
                case "c":
                    break;
                default:
                    System.out.println("Invalid choice.Try again");
            }

        } while(!choice.equalsIgnoreCase("c"));
        System.out.println("I guess your number is "+guessNumber);
    }
    public static void display(){
        System.out.println("'h' higher");
        System.out.println("'l' lower");
        System.out.println("'c' correct");
    }

}