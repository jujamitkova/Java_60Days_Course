import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Enter a string!");
        Scanner scanner=new Scanner(System.in);
        String text=scanner.nextLine().toLowerCase();
        String vows_list="aoeiuy";
        int vows_length=vows_list.length();
        String condition="yes";
        int length = text.length();
        int counter_vowels=0;
        int counter_consonant=0;
        letter_for:for (int i = 0; i <length; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            char letter=text.charAt(i);
            if (!Character.isLetter(letter)){
                 continue;
            }
            for (int j=0;j<vows_length;j++){
                if(letter==vows_list.charAt(j)){
                    counter_vowels+=1;
                    continue letter_for;
                }


            }
            counter_consonant+=1;


        }
        
    System.out.println("Total vowels: "+counter_vowels);
    System.out.println("Total consonants: "+counter_consonant);
    //System.out.pr
    }
}