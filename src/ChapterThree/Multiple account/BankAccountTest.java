import java.util.Scanner;

public class BankAccountTest{
    public static void main(String []args){
        BankAccount bankAccountTest1 = new BankAccount(0013, "Ojo Oluwabukunmi", 100);
        BankAccount bankAccountTest2 = new BankAccount(3185, "Ojo Solomon", 10);

        Scanner input = new Scanner(System.in);
        System.out.println("Enter amount to deposit");
        double totalDeposit = input.nextDouble();
        bankAccountTest1.deposit( totalDeposit);

        System.out.println("Your account balance is: " + bankAccountTest1.getAccountBalance());



        System.out.println("Enter amount to withdraw");
        double totalWithdrawal = input.nextDouble();
        bankAccountTest1.withdraw( totalWithdrawal);

        System.out.println("Your account balance is: " + bankAccountTest1.getAccountBalance());

        System.out.println("Plese enter the amount you want to transfer:");
        double amountTransfer =input.nextDouble();
        bankAccountTest1.transfer(bankAccountTest2, amountTransfer);



    }
}