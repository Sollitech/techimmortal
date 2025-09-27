import java.util.Scanner;
public class BankAccount{
    private int accountNumber;
    private String accountHolder;
    private double balance;
    public BankAccount(int accountNumber, String accountHolder, double balance){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
    public void setAccountNumber(int accountNumber){
        this.accountNumber = accountNumber;}

    public int getAccountNumber(){
        return accountNumber;
    }

    public void setAccountHolder(String accountHolder){
        this.accountHolder = accountHolder;}

    public String getAccountHolder(){
        return accountHolder;
    }

    public void setAccountBalance(double balance){
        this.balance = balance;}

    public double getAccountBalance(){
        return balance;
    }




    public void deposit( double amount){
        if(amount > 0){
            balance =+ amount;
            System.out.printf("Deposit of %.2f was successful.%n", amount);
        }
    }

    public void withdraw(double amount){
        if (balance < amount){
            System.out.println("Insufficient balance");
        }else{
            balance -= amount;
            System.out.printf("Withdrawal of %.2f was successful from %s's account.%n", amount, accountHolder);
        }
    }

    public void transfer(BankAccount otherAccount, double amount){
        if (balance < amount){
            System.out.println("Insufficient balance");
        }else{
            balance -= amount;
            otherAccount.balance += amount;
            System.out.printf("Transfer of %.2f was successful from %s's account into %s' account.%n", amount, accountHolder, otherAccount.accountHolder);
            System.out.printf("%s  your balance is %.2f  %n",accountHolder, balance );
            System.out.printf("%s  your balance is %.2f  %n",otherAccount.accountHolder, otherAccount.balance );
        }
    }


}