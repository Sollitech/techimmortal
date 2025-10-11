package ChapterFour.DanglingElseProblem;
import java.util.Scanner;
public class DanglinElseProblem {


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("What is the value of X?;");
        int x = input.nextInt();

        System.out.println("What is the value of y?:");
        int y = input.nextInt();

        if (x > 5) {
            if (y > 5) {
                System.out.println("x and y are > 5");
            }else{
                System.out.println("x is <= 5");
                }
        }
    }
}