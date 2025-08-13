import java.util.Arrays;
import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public  static void main(String[] args) {
        // Declare and initialize an array with 10 integers
        int[] numbers = {12, 43, 56, 78, 34, 23, 89, 90, 65, 31};

        System.out.println("Original Arrays: "+Arrays.toString(numbers));
        int sum=calculateSum(numbers);
        shuffleArray(numbers);
        int min=findMin(numbers);
        int max =findMax(numbers);
        //int [] sortedNumbers=Arrays.sort(numbers);
       // calculateSum newSum =new calculateSum();
        Arrays.sort(numbers);
        System.out.println("Shuffled Arrays: "+Arrays.toString(numbers));
        System.out.println("Sum of the array: "+sum);
        System.out.println("Minimum value in the array: "+min);
        System.out.println("Maximum value in the array: "+max);
        System.out.println("Sorted Array: "+Arrays.toString(numbers));
        // Display the original array
        // Shuffle the array
        // Find and display the sum, minimum, and maximum of the array
        // Sort the array and display the sorted array
        //TODO

    }
    // Method to shuffle the array
    public static void shuffleArray(int[] array) {
        Random random = new Random();
        int temp;
        for (int i = array.length - 1; i >0; i--) {
            // Swap the elements
           int j=random.nextInt(i+1);
           temp=array[i];
           array[i]=array[j];
           array[j]=temp;
        }
    }
    // Method to calculate the sum of the array
    public static int calculateSum(int[] array) {
        int sum=0;
        for(int element: array){
            sum+=element;
        }
        return sum;
    }
    // Method to find the minimum value in the array
    public static int findMin(int[] array) {
        int min = array[0];
        for (int number:array){
            if (number<min){
                min=number;
            }
        }
        return min;
    }

    // Method to find the maximum value in the array
    public static int findMax(int[] array) {
        int max = array[0];
        for (int number:array){
            if (number>max){
                max=number;
            }
        }
        return max;
    }
}