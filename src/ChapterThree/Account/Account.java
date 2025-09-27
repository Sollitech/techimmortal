public class Account {
	private String name;
	private double balance;



	public Account(String name, double balance){
	this.name = name;
	if( balance >= 0.0){
	this.balance = balance;
	}
	
	}
	
	public void setName(String name){
		this.name = name;
		
		}
	public String getName(){
	return this.name = name;
	}

	public void setBalance(double balance){
	this.balance= balance;
	}
	public double getBalance(){
	return this.balance;
	}

	public void deposit(double amount){
	if(amount > 0.0){
	
	System.out.printf("You have successful desposited %.2f%n", amount);
	balance = amount + balance;
	System.out.printf("%s Your new balance is #%.2f%n",this.name, this.balance);
	
	}
	}

	public void withdraw(double amount){
	if(balance < amount){
	System.out.println("Withdrawal amount exceeded account balance.");
	}else{
	System.out.printf("Withdrawal of %.2f  was successful %n", amount);
	balance = balance - amount;
	System.out.printf("%s Your new balance is #%.2f%n",this.name, this.balance);
	}
	
	}
	
}