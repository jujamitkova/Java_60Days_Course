import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Welcome");
        System.out.println("Target score");
        int targetScore=scanner.nextInt();
        scanner.nextLine();
        Game game =new Game(targetScore);
        boolean playing= true;
        while(playing){
            System.out.println(" r- roll, s - stop");
            char choice=scanner.next().charAt(0);
            if (choice=='r'){
                game.rollDice();
                game.displayScore();
                if(game.isTargetReached())
                {
                    System.out.println("reached target");
                    playing=false;
                }}
                else if(choice=='s'){
                    System.out.println("Choose stop");
                    game.displayScore();
                    playing=false;
                }
                else {
                    System.out.println("Invalid choice1 ");

            }
        }


    }
}