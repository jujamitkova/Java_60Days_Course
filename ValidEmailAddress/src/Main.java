import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter an email address: ");
        String email= scanner.nextLine();
        boolean validEmail=isValidEmail(email);
        if (validEmail){
            System.out.println("The email address is valid.");
        }
        else {
            System.out.println("The email address is invalid.");
        }

    }
    public static boolean isValidEmail(String email){
        int count =0,count_empty=0,j=0;
         for (int i=0;i<email.length();i++){
            if (email.charAt(i)=='@')
            {
                count+=1;
            }
        }
        if(count!=1 ){
            return false;

        }
        if(email.contains(" ")){
            return false;
        }
        int atIndex=email.indexOf('@');
        if (atIndex<1 || atIndex==(email.length()-1))
        {
            return false;
        }
        String domainPart=email.substring(atIndex+1);
       if (!domainPart.contains(".")){
           return false;
       }
       int dotIndex=domainPart.indexOf(".");
       if(dotIndex<1|| dotIndex==(domainPart.length()-1)){
           return false;
       }
        //}
       return true;
    }
}