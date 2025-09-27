package ChapterFour;
import java.util.Arrays;
import java.util.Scanner;

public class GasMileage {
    public static void main(String []args){
        int miles = 0;
        int gallon = 0;
        int totalMiles = 0;
        int totalGallons =0;
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the miles travelled(-1 to exit):");
        miles = input.nextInt();

        while(miles != -1){

            System.out.println("Enter the gallon used(-1 to exit):");
            gallon = input.nextInt();
            double milesPerGallon = (double) miles/gallon;
            System.out.printf("The  miles per gallon is %f%n ", milesPerGallon);

            totalGallons += gallon;
            totalMiles += miles;

            double combineMilesPerGallon = (double) totalMiles/totalGallons;
            System.out.printf("The total miles per gallon is %f%n ", combineMilesPerGallon);

            System.out.println("Enter the miles travelled(-1 to exit):");
            miles = input.nextInt();





        }



    }
}
