package ChapterFour.ReadingNumber;
import java.util.Scanner;
public class ReadingNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter an integer:");
        int firstNumber = input.nextInt();
        while(firstNumber > 0){
            System.out.println("Enter an integer:");
            int sum = input.nextInt();


            int totalSum= sum + firstNumber;

            System.out.println(totalSum);



            firstNumber++;
            if(totalSum == firstNumber) {
                break;
            }

        }

    }
}