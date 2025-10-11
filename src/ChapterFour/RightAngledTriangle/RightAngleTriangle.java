package ChapterFour.RightAngledTriangle;
import java.util.Scanner;

public class RightAngleTriangle {
    public static void  main(String [] args) {
        int base = 0;

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the value of the length:");
        int length = input.nextInt();

        while( base <= length){
            int lengthBase = 0;
            while(lengthBase <= base){
                System.out.print("*");
                lengthBase++;
            }
            System.out.println();
            base++;
        }


    }}