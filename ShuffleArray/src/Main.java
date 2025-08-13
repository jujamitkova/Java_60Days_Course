import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

                // Example input
                int[] nums = {2, 5, 1, 3, 4, 7};
                int n = nums.length / 2; // Determine the value of n
        Arrays.toString(nums);
                // Step 1: Create a new array to store the rearranged elements
                int[] rearranged = new int[nums.length];

                // Step 2: Rearrange the array in the form [x1, y1, x2, y2, ..., xn, yn]
                for (int i = 0; i < n; i++) {
                    rearranged[2 * i] =  nums[i];// COMPLETE THIS PART
                            rearranged[2 * i + 1] = nums[n+i];// COMPLETE THIS PART
                }
                int sum=0;
                for(int i:rearranged){sum+=i;}
                System.out.println("The sum is "+sum);
                
                // Step 3: Print the rearranged array
                System.out.print("Rearranged array: ");
                for (int i : rearranged) {
                    System.out.print(i + " ");
                }
            }
        }



