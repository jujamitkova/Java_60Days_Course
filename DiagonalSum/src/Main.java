import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Enter the size of square matrix:");
        Scanner scanner=new Scanner(System.in);
        int size=scanner.nextInt();
        scanner.nextLine();
        int[][] matrix=new int[size][size];
        //Read the matrix
        System.out.println("Enter the element of the matrix:");
        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                matrix[i][j]=scanner.nextInt();
            }
        }
        //Display the matrix
       for(int[] rows:matrix){
            for(int cell:rows){
                System.out.print(cell+" ");
            }
            System.out.print("\n");
        }
       int sum=0;
        for (int i = 0; i <size; i++) {
            for(int j=0;j<size;j++){
                if(i==j){
                    sum+=matrix[i][j];
                }
                else if(i+j==size-1)
                {
                    sum+=matrix[i][j];
                }
                else {sum=sum;}
            }

        }
       System.out.println("Sum is :"+sum);
    }
}