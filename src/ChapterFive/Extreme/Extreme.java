package ChapterFive.Extreme;
import java.util.Scanner;
public class Extreme {
    public static void main(String[] args) {
        int count = 2;



            Scanner input = new Scanner(System.in);
            System.out.println("Enter number of times: ");
            int preferred = input.nextInt();

        System.out.println("Enter the number 1: ");
        int number = input.nextInt();
        int minInt = number;
        int maxInt = number;


        while (count <= number){
            System.out.println("Enter the number" + count  );
            number = input.nextInt();
            if( number <= minInt){
                minInt = number;
            }

            if(number > maxInt){
                maxInt = number;
            }
            count++;
        }
        int sum = maxInt + minInt;

        System.out.println("The maximum number is:" + maxInt);
        System.out.println("The maximum number is:" + minInt);
        System.out.println("The maximum number is:" + sum);

        }

}
