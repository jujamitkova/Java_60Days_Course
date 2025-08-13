import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Enter a string: ");
        Scanner scanner=new Scanner(System.in);
        String text=scanner.nextLine();
        String newText=recursionString(text,text.length());
        System.out.println("New str: "+newText);

    }
    public static String recursionString(String text,int n){
        if (n==0){
            return text.substring(n,n);
        }
        else{
            return text.charAt(n-1)+recursionString(text,n-1);
        }
    }
}