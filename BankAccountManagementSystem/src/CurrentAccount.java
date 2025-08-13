public class CurrentAccount extends BankAccount{
    public CurrentAccount(double balance, String accountNumber,String accountHolder){
        this.setBalance(balance);
        this.setAccountNumber(accountNumber);

        System.out.println("Account created successfully!");
    }
    @Override
    public void withdraw(double amount) {
        double balance = this.getBalance();
        if(balance-amount<-500){
            System.out.println("Overdraft limit exceeded");
            }else {
            balance-=amount;
            this.setBalance(balance);
        }

    }
}
