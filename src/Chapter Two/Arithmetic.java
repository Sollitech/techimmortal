import java.util.Scanner;
public class Arithmetic{
	public static void main(String [] args){
	Scanner input = new Scanner(System.in);
	System.out.println("Input your first number");
	int firstNumber = input.nextInt();
	System.out.println("Input your second number");
	int secondNumber = input.nextInt();
	System.out.println("Input your third number");
	int thirdNumber = input.nextInt();
	int sum = (firstNumber + secondNumber + thirdNumber);
	int average = (firstNumber + secondNumber + thirdNumber) / 3;
	int product = firstNumber * secondNumber * thirdNumber;
	System.out.println("The sum of the inputted numbers is: " + sum);
	System.out.println("The average of the inputted numbers is: " + average);
	System.out.println("The  product of the inputted numbers is: " + product);


	
	}
}