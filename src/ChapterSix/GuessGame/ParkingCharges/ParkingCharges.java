package ChapterSix.GuessGame.ParkingCharges;
import java.util.Scanner;

public class ParkingCharges {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int customer = 1;
       double totalReceipt = 0.0;

        System.out.println("Enter number of hour(s) parked by the customer:");
        System.out.println("Enter -1 to stop.\n");
        while(true){
            System.out.printf("Customer %d hour", customer);
            int hours = input.nextInt();
            if(hours ==-1){
                break;
            }

            double charges = chargesCalculator(hours);
            totalReceipt += charges;

            System.out.printf("Customer %d charges is: %.2f%n", customer, charges);


            customer++;
        }
        System.out.printf("Total running of yesterday\s ticket is: %.2f%n", totalReceipt);

    }
    public static double chargesCalculator(double hours){
        double charges = 2.0;
        if(hours > 3){
            charges += Math.ceil(hours - 3) * 0.5;
        }
        if (charges > 10){
            charges=10;
        }
        return charges;
    }
}
