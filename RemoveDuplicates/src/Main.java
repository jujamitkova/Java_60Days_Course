import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        int[] array={2,5,4,3,2,12,6,7,2,3,4,8};
        ArrayList<Integer> newArray=removeDuplicate(array);
        for (int i = 0; i <newArray.size() ; i++) {
            System.out.print(newArray.get(i));
        }
       // System.out.println(Arrays.toString(newArray));
        //System.out.print(Arrays.toString(array));
       //  Arrays.
    }
    public static ArrayList<Integer> removeDuplicate(int[] array){
       // int[] newArray=new int[array.length];
        ArrayList<Integer> newArray=new ArrayList<>();
        Arrays.sort(array);
        int counter=0;
        for (int i = 0; i < array.length-1 ; i++) {
            if(array[i]!=array[i+1]){
                //newArray[counter]=array[i];
                //counter+=1;
                newArray.add(array[i]);

            }
        }
        newArray.add(array[array.length -1]);
       // newArray[counter]=array[array.length -1];
        //counter+=1;
       // int[] result=new int[counter];
       // for (int i = 0; i <counter ; i++) {
       //     result[i]=newArray[i];

       // }
        return newArray;
    }
}