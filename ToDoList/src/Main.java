import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int choice;
        ArrayList<String> toDoList=new ArrayList<>();
        System.out.println("Welcome to the TODO List Application");
        do {
            displayMenu();
            System.out.print("Enter your choice: ");
            choice= scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    addTask(toDoList,scanner);
                    break;
                case 2:
                    removeTask(toDoList,scanner);
                    break;
                case 3:
                    displayTask(toDoList,scanner);
                    break;
                case 4:
                    System.out.println("Exiting the TODO List Application.Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.Please select a valid option. ");
            }
        }
        while(choice!=4);
        if(choice>4){
            System.out.println("Invalid choice!");
        }

    }
    public static void displayMenu(){
        System.out.println("1. Add a task");
        System.out.println("2. Remove a  task");
        System.out.println("3. Display task");
        System.out.println("4. Exit");

    }
    public static void addTask(ArrayList<String> toDoList,Scanner scanner){
        System.out.println("Enter the task to add: ");
        String task=scanner.nextLine();
        toDoList.add(task);    }

    public static void removeTask(ArrayList<String> toDoList,Scanner scanner){
        if(toDoList.isEmpty()){
            System.out.println("The TODO list is currently empty. Nothing to remove");
            return;
        }
        displayTask(toDoList,scanner);
        System.out.println("Enter the task number to remove");
        int taskNumber=scanner.nextInt();
        scanner.nextLine();
        if (taskNumber<1||taskNumber> toDoList.size()){
            System.out.println("Invalid task number. Try again");
        }
        else {
            toDoList.remove(taskNumber-1);
        }
    }
    public static void displayTask(ArrayList<String> toDoList,Scanner scanner){
       if(toDoList.isEmpty()){
           System.out.println("The TODO list is currently empty.");
           return;
       }
       System.out.println("TODO List:");
        for (int i = 0; i <toDoList.size() ; i++) {
            System.out.println((i+1)+". "+toDoList.get(i));

        }
        scanner.nextLine();

    }
}