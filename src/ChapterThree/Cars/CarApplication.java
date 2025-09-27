import java.util.Scanner;

public class CarApplication{
    public static void main(String[] args){
        Cars carApplication1 = new Cars ( "Lexus", "2024", 25000000);
        Cars carApplication2 = new Cars ("Toyotal", "2024", 30000000);

        System.out.println("Here is the price for "+ carApplication1.getModel() +" " +   carApplication1.getPrice());
        System.out.println("Here is the price for "+ carApplication2.getModel()  + " " + carApplication2.getPrice());


        carApplication1.discountOnCars(5);
        carApplication2.discountOnCars(7);

        System.out.println("Here is the price for "+ carApplication1.getModel() +" after discount" +   carApplication1.getPrice());
        System.out.println("Here is the price for "+ carApplication2.getModel()  + "after discount " + carApplication2.getPrice());
    }




}