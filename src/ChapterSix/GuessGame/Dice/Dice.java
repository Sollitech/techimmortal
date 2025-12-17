package ChapterSix.GuessGame.Dice;

import java.security.SecureRandom;


public class Dice {

    public static void main(String[] args) {
        SecureRandom randomNumbers = new SecureRandom();
        int getFaceOfDice1 = 0;
        int getFaceOfDice2 = 0;
        int getFaceOfDice3 = 0;
        int getFaceOfDice4 = 0;
        int getFaceOfDice5 =0;
        int getFaceOfDice6 = 0; 

        for (int counter = 1; counter <= 60_000_000; counter++){
            int face = 1 + randomNumbers.nextInt(6);
            switch(face){
                case 1:
                    ++getFaceOfDice1;
                    break;
                case 2:
                    ++getFaceOfDice2;
                    break;
                case 3:
                    ++getFaceOfDice3;
                    break;
                case 4:
                    ++getFaceOfDice4;
                    break;
                case 5:
                    ++getFaceOfDice5;
                    break;
                case 6:
                    ++getFaceOfDice6;
                    break;
            }

        }
        System.out.println("Face\tFrequency");
        System.out.printf("1\t%d%n2\t%d%n3\t%d%n4\t%d%n5\t%d%n6\t%d", getFaceOfDice1,getFaceOfDice2,
                getFaceOfDice3,getFaceOfDice4, getFaceOfDice5,getFaceOfDice6);
    }
}
