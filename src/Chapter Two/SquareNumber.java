import java.util.Scanner;
public class SquareNumber{
	public static void main(String [] args){
		Scanner input = new Scanner(System.in);
		System.out.print("Enter the first number:");
		int firstNumber = input.nextInt();
		System.out.print("Enter the second number:");
		int secondNumber = input.nextInt();
		int squareOfFirstNumber = (firstNumber * firstNumber);
		int squareOfSecondNumber = (secondNumber * secondNumber);
		int sumOfSquared = squareOfFirstNumber + squareOfSecondNumber;
		int differenceOfSquared = squareOfFirstNumber - squareOfSecondNumber;

		System.out.println("The square of the first number is: "+squareOfFirstNumber );
		System.out.println("The square of the first number is: "+squareOfSecondNumber );
		System.out.println("The sum of square  is: "+sumOfSquared );
		System.out.println("The difference of square  is: "+differenceOfSquared );
	}
}