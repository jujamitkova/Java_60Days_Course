import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String[] wordList={"poison","magic","book"};
        Random random = new Random();

        int playerScore=0;
        System.out.println("Welcome to Word Scramble Wizard!");
        System.out.println("Unscramble the magic words to score points!");
        Scanner scanner=new Scanner(System.in);
        boolean playAgain=true;
        //int attempts=3;
        while(playAgain){
            int attempts=3;
            String word= wordList[random.nextInt(wordList.length)];
            String scrambledWord=scrambleWord(word);
            System.out.println("Scrambled world: "+scrambledWord);

            while (attempts>0) {
                System.out.print("Your guess: ");
                String wordEntered=scanner.nextLine();
                if (word.equalsIgnoreCase(wordEntered)) {
                    System.out.println("Correct! You've unscrambled the word.");
                    playerScore += 1;
                    System.out.println("Your current score: " + playerScore);
                    attempts=0;
                } else {

                    attempts -= 1;
                    System.out.println("Wrong! Attempts remaining: " + attempts);
                }
            }

            System.out.println("Do you want to play again? (yes/no)");
            String response=scanner.nextLine();
            playAgain = response.equalsIgnoreCase("yes");
    }


    }
    public static String scrambleWord(String word){
        char[] wordArray = word.toCharArray();
        Random random=new Random();
        for(int i=wordArray.length-1;i>0;i--){
            int j=random.nextInt(i);
            char temp=wordArray[i];
            wordArray[i]=wordArray[j];
            wordArray[j]=temp;

        }
        return new String(wordArray);
    }
}