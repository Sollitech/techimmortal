package ChapterFour.PalinDrome;
import java.util.Scanner;
public class PalinDrome {
    public static void main(String[] args) {
                Scanner input = new Scanner(System.in);
        System.out.println("Enter a Value");
        int number = input.nextInt();



        int reverNumb =0;
        int tempNum = number;

        while(tempNum !=0 ) {
            int myDigit = tempNum % 10;
            reverNumb = reverNumb * 10 + myDigit;
            tempNum /= 10;


        }

        if(number == reverNumb){
            System.out.println(number + "is a PalinDrome");
        }
        else {
            System.out.println(number + "is not a PalinDrome");
        }



    }
}
