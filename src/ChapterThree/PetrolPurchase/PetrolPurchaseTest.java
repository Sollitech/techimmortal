import java.util.Scanner;
public class PetrolPurchaseTest {
    public static void main(String[] args) {
        PetrolPurchase petrolPurchase = new PetrolPurchase("Adesanya", "Diesel", 10, 1200, 20);

        System.out.println("The Petrol Station is at:" + petrolPurchase.getLocation());
        System.out.println("The Price of petrol is:" + petrolPurchase.getPrice());
        System.out.println("The type of petrol bought is:" + petrolPurchase.getGasoline());
        System.out.println("The quantity bought is :" + petrolPurchase.getQuantity());
        System.out.println("The discount given is:" + petrolPurchase.getPercentageDiscount());
        System.out.println("The total amount bought is:" + petrolPurchase.getPurchaseAmount());
    }
}
