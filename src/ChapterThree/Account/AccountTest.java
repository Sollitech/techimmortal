import java.util.Scanner;

public class AccountTest{
	public static void main(String [] args){
		Account accountTest1 = new Account("Solomon", 1000);
		Account accountTest2 = new Account("Temitayo", 500);

	
	Scanner input = new Scanner(System.in);
		
	System.out.println("Enter the amount to deposit:");
	double depositAmt = input.nextDouble();
	accountTest1.deposit(depositAmt);
	displayAccount(accountTest1);
	
	System.out.println("Enter the amount to withdraw:");
	double withdrawAmt = input.nextDouble();
	accountTest1.withdraw(withdrawAmt);
	displayAccount(accountTest1);
	
	
		

	}
	
	public static void displayAccount(Account account){
	System.out.printf("%s balance: $%.2f%n, account.getName(), account.getBalance()");
	}

}