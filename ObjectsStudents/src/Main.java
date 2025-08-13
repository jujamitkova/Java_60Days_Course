import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
    System.out.println("How many students do you want to enter?");
        Scanner scanner=new Scanner(System.in);
        int numStudents=scanner.nextInt();
        scanner.nextLine();
        Student[] students;
        students = new Student[numStudents];
        for (int i = 0; i < numStudents; i++) {
            System.out.println("Enter name");
            String name=scanner.nextLine();
            int age=scanner.nextInt();
            scanner.nextLine();
            students[i]=new Student(name,age);
        }
        for (int i = 0; i < numStudents; i++) {
            students[i].displayData();
        }
        findOldest(students);
        averageAge(students);

    scanner.close();
    }
    public static void findOldest(Student[] students){
        int oldest=0;
        for (int i = 0; i < students.length; i++) {
            if(students[i].age>students[oldest].age){
                oldest=i;
            }

        }
        System.out.println("The oldest student is ");
        students[oldest].displayData();
    }
    public static void averageAge(Student[] students){
        double averageAge=0;
        for (int i = 0; i < students.length; i++) {
            averageAge+=students[i].age;
        }
        if(students.length!=0){averageAge/=students.length;
        System.out.println("Average age: "+averageAge);}
        else{System.out.println("No students entered!");}

    }
}