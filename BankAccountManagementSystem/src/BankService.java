import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class BankService {
    Scanner scanner=new Scanner(System.in);
    ArrayList<BankAccount>  accountList=new ArrayList<BankAccount>();
    public void createAccount(){
        System.out.println("Enter account number");
        String accountNumber=scanner.nextLine();
        System.out.println("Enter account holder");
        String accountHolder=scanner.nextLine();
        System.out.println("Enter account balance");
        double balance=scanner.nextDouble();
        System.out.println("Enter account Type");
        System.out.println("1. Saving Account");
        System.out.println("2. Current account");
        int accountType=scanner.nextInt();
        scanner.nextLine();
        if(accountType==1){
            accountList.add(new SavingAccount(balance,accountNumber,accountHolder));
        }else if(accountType==2){
            accountList.add(new CurrentAccount(balance,accountNumber,accountHolder));
        }
        else {System.out.println("Invalid account type");
        }
    }

    public void deposit(){
        System.out.println("Enter account number");
        String accountNumber=scanner.nextLine();
        int accountIdntfr=0;
        System.out.println("Enter deposit amount");
        double depostit= scanner.nextDouble();
        scanner.nextLine();
        for (int i = 0; i < accountList.size(); i++) {
            if(Objects.equals(accountList.get(i).getAccountNumber(), accountNumber))  {
                accountIdntfr=i;
                break;
            }
        }
       accountList.get(accountIdntfr).deposit(depostit);

    }
    public void checkBalance(){
        System.out.println("Enter account number");
        String accountNumber=scanner.nextLine();
        int accountIdntfr=0;
        for (int i = 0; i < accountList.size(); i++) {
            if(Objects.equals(accountList.get(i).getAccountNumber(), accountNumber))  {
                accountIdntfr=i;
                break;
            }
        }
       double balance= accountList.get(accountIdntfr).getBalance();
        System.out.println("Current balance is: "+balance);

    }
}
