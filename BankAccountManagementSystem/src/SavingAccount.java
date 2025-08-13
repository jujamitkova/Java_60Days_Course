public class SavingAccount extends BankAccount{

    public SavingAccount(double balance, String accountNumber,String accountHolder){
        this.setBalance(balance);
        this.setAccountNumber(accountNumber);
        this.setAccountHolderName(accountHolder);
        System.out.println("Account created successfully!");
    }
    @Override
    public void withdraw(double amount) {
        double balance = this.getBalance();
        if(balance-amount<100){
            System.out.println("Insufficient funds. Minimum balance of $100 required");
            }else {
            balance-=amount;
            this.setBalance(balance);
        }

    }
}
