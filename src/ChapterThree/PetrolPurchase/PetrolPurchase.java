import java.util.Scanner;

public class PetrolPurchase {
    private String location;
    private String gasoline;
    private int quantity;
    private double price;
    private double percentageDiscount;

    public  PetrolPurchase(String location, String gasoline, int quantity, double price, double percentageDiscount) {
        this.location = location;
        this.gasoline = gasoline;
        this.quantity = quantity;
        this.price = price;
        this.percentageDiscount = percentageDiscount;
    }




    public void setLocation(String location) {
        this.location = location;
    }
    public String getLocation() {
        return location;
    }
    public void setGasoline(String gasoline) {
        this.gasoline = gasoline;
    }
    public String getGasoline() {
        return gasoline;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;

    }
    public int getQuantity() {
        return quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public double getPrice() {
        return price;
    }
    public void setPercentageDiscount(double percentageDiscount) {
        this.percentageDiscount = percentageDiscount;
    }
    public double getPercentageDiscount() {
        return percentageDiscount;
    }


    public double getPurchaseAmount() {

        double grossAmount = quantity * price;
        double discount = grossAmount * (percentageDiscount/100);
        if(percentageDiscount == 0){

            return grossAmount;}
        else return grossAmount - discount;

    }

}
