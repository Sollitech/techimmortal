import java.util.Scanner;
public class Comparing{
	public static void main(String [] args){

	Scanner input = new Scanner(System.in);
	
	System.out.println("Enter your preferred Number: ");
	int number = input.nextInt();
	int squareOfNumber = (number * number);
	int sumOfNumber = number + squareOfNumber; 
	System.out.println("The square of the number is: "+squareOfNumber);
	
	if(sumOfNumber > 100){
		System.out.println(sumOfNumber +" is greater than " + 100);
	}
	
	if(sumOfNumber == 100){
		System.out.println(sumOfNumber +" is equal to " + 100);
	}
	if(sumOfNumber != 100){
		System.out.println(sumOfNumber +" is not equals to " + 100);
	}
	if(sumOfNumber < 100){
		System.out.println(sumOfNumber +" is lower than " + 100);
	}
	
	}
}