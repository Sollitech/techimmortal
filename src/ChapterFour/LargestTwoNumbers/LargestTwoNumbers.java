package ChapterFour.LargestTwoNumbers;
import java.util.Scanner;
public class LargestTwoNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number = 0;
        int counter = 0;
        int largestNumber = 0;
        int secondLargestNumbers =0;
        while(counter <10){
            System.out.println("Kindly enter your preferred number:");
            number = input.nextInt();
            if(number > largestNumber) {
                secondLargestNumbers = largestNumber;
                largestNumber = number;


            }




            counter++;
        }
        System.out.println("The second largest Number is"+ secondLargestNumbers);
        System.out.println("The largest Number is "+ largestNumber );

    }
}
