package ChapterSix.GuessGame;
import java.security.SecureRandom;
import java.util.Scanner;

public class GuessGame {
    public static void main(String[] args) {
        SecureRandom randomNumber = new SecureRandom();
        Scanner input = new Scanner(System.in);
        int random = randomNumber.nextInt(1,10);




        for(int trial = 1; trial <= 3; trial++){
            System.out.println("Enter your number: ");
            int guessedNumber = input.nextInt();
            if(random == guessedNumber){
                System.out.println("You guessed the right answer " + random);
                break;

            }
            else{
                System.out.println("The number entered is incorrect, Try again");

            }
        }
        System.out.println(random);

    }
}
