import java.util.Random;

public class Question {
    private int operand1;
    private int operand2;
    private char operator;
    private double result;

    //Constructor default
    public Question(){
        Random random =new Random();
        this.operand1=random.nextInt(100)+1;
        this.operand2=random.nextInt(100)+1;
        char[] operations={'+','-','/','*'};
        this.operator=operations[random.nextInt(4)];
        caclulateresult();

    }
    private void caclulateresult(){
        switch (this.operator){
            case '+':
                result=operand1+operand2;
                break;
            case '-':
                result=operand1-operand2;
                break;
            case '*':
                result=operand1*operand2;
                break;
            case '/':
                if(operand2==0){result=operand1;}
                else{result= (double) operand1 /operand2;}
                break;

        }
    }
    public void displayQuestion(){
        System.out.println("What is "+operand1+" "+operator+" "+ operand2+"?");
    }
    public boolean checkResult(double result){
        if(this.result==result){
            System.out.println("Correct answer");
            return true;
        }
        else {
            System.out.println("Incorrect answer");
            return false;
        }
    }
}
