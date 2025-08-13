import java.util.Scanner;

public class MathQuizClass {
    Question[] questions= new Question[5];
    int score;
    //Scanner scanner=new Scanner(System.in);

    public MathQuizClass(){
        this.score=0;
    }
    public void askQuestion(Scanner scanner) {
        for (int i = 0; i < 5; i++) {
            questions[i] = new Question();
            questions[i].displayQuestion();
            System.out.println("Answer: ");
            double answer=scanner.nextDouble();
            if(questions[i].checkResult(answer)){
                score+=1;
            }
        }
    }
    public void displayResult()
    {
        System.out.println("Your score is : "+this.score);
    }
}
