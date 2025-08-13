import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int choice=6;
        Scanner scanner=new Scanner(System.in);
        BankService bankService=new BankService();
        while(choice!=5){
            System.out.println("1. Create account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check balance");
            System.out.println("5. Exit");
            choice=scanner.nextInt();
            scanner.nextLine();
            switch (choice){
                case 1:
                    bankService.createAccount();
                    break;
                case 2:
                    bankService.deposit();
                    break;
                case 4:
                    bankService.checkBalance();
                    break;
                case 5:
                    System.out.println("Exit Application.");
                    break;
                default:
                    System.out.println("Invalid choice.Please enter again your choice!");

            }

        }

    }
}