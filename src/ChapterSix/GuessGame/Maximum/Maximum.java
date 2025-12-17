package ChapterSix.GuessGame.Maximum;
import java.util.Scanner;
public class Maximum {
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
        System.out.println("Enter three Number separated by a space");

        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        int response = maximum(number1, number2, number3);
        System.out.println("The maximum number " + response);
    }
    public static int maximum(int x, int y, int z){
        int maximumNumber = x;

        if (y > maximumNumber){
            maximumNumber = y;
        }
        if(z > maximumNumber){
            maximumNumber = z;
        }

        return maximumNumber;
    }
}
