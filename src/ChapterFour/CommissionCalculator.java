package ChapterFour;

import java.util.Scanner;

public class CommissionCalculator {
    public static void main(String[] args) {


        double grossSales = 0;
        double earnings = 200;
        Scanner input = new Scanner(System.in);
        System.out.println("Did you sell any item for last week? 1 for Yes or 0 for No):\n");
        double soldItems = input.nextInt();


        while (soldItems == 1) {

            if (soldItems == 1) {
                System.out.println("Enter the value of the item sold (0 to exit)");
                 double mySoldItems = input.nextDouble();

                if (mySoldItems == 0) {
                    break;

                }
            }

            if (soldItems == 0) {
                System.out.printf("Your earning is %.2f%n", earnings);


            } else if (soldItems != 1 && soldItems != 0) {
                System.out.println("Enter the correct value");
                soldItems = input.nextDouble();
                soldItems++;
            }

            grossSales += soldItems;

            earnings += (0.09 * grossSales);
            System.out.printf("the total earning is $ %.2f%n ", earnings);
        }
            soldItems++;





    }
}








