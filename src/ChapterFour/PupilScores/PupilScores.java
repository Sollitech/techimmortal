package ChapterFour.PupilScores;
import java.util.Scanner;
public class PupilScores {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Did you seat for this Exam? Enter 1 for Yes or 0 for No:");
        int isScores = input.nextInt();

        while(isScores ==1){
            System.out.println("Enter your scores:");
            int scores = input.nextInt();
            if(scores < 50){
                System.out.println("You failed this course");
            }
            if(scores >=50 && scores < 70){
                System.out.println("You passed, A very Good result");
            }
            else if(scores >= 70){
                System.out.println("You passed, An Excellent Result");

            }

        }
        isScores++;
    }
}
