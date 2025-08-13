public abstract class BankAccount {
    private String accountNumber;
    private double balance;
    private String accountHolderName;

    public void deposit(double amount){
        this.balance+=amount;
    }
    public abstract void withdraw(double amount);
    public String getAccountNumber(){
        return this.accountNumber;
    }
    public String getAccountHolderName(){
        return this.accountHolderName;
    }
    public double getBalance(){
        return this.balance;
    }

    public void setAccountNumber(String number){
        this.accountNumber=number;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
