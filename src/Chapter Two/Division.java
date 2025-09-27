import java.util.Scanner;
public class Division{
	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	System.out.println("Input your preferred number");
	int number = input.nextInt();
	int newDivision = number % 3;
		System.out.println(newDivision + "is divisible by 3");	
	
	
	
	}
}