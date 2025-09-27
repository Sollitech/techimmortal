package ChapterFour.LargestNumber;
import java.util.Scanner;

public class LargestNumber {

    public static void main(String[] args) {
        int counter = 0;
        int number = 0;
       int largestNumber = 0;


        while(counter <= 10){
            Scanner input = new Scanner(System.in);
            System.out.println("Input your number:");
            number = input.nextInt();

            if( number > largestNumber){
                largestNumber = number;

            }
            counter++;
        }


        System.out.println("The largest number is " + largestNumber);





    }
}
