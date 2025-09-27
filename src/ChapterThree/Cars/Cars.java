import java.util.Scanner;
public class Cars{
    private String model;
    private String year;
    private double price;

    public Cars (String model, String year, double price){

        this.model = model;
        this.year = year;
        this.price = price;

    }
    public void setModel(String model){
        this.model = model;
    }
    public String getModel(){
        return this.model;
    }

    public void setYear(String year){
        this.year = year;
    }
    public String getYear(){
        return this.year;
    }

    public void setPrice(double price){
        this.price = price;
    }
    public double getPrice(){
        return this.price;
    }


    public void discountOnCars(double discount){
        if (discount > 0){
            price = price - (price * discount/100);
        }
    }



}