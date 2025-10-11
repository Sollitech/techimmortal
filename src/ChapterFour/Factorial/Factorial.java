package ChapterFour.Factorial;

import java.util.Scanner;

public class Factorial {
    public static void main(String[]ars){
       int counter = 1;
       int factorial = 1;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a positive integer:");
        int n = input.nextInt();
        while(n < 0) {
            System.out.println("Wrong integer, Enter a valid integer:");
            n = input.nextInt();
            n++;


        }


        while(counter <= n){
            factorial *= counter;

            System.out.println(factorial);

            counter++;

        }
    }
}
