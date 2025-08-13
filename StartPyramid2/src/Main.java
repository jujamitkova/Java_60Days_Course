import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Enter number of levels");
        Scanner scanner=new Scanner(System.in);
        int level=scanner.nextInt();
        scanner.nextLine();
        //for(int k=;)
        for (int i = 1; i <= level; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            for(int j=1;j<=i+level-1;j++){
                if(j<=level-i){System.out.print(" ");
            }else{
                    System.out.print("*");
                }

        }
            System.out.println();
        }
    }
}