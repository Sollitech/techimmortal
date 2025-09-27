package ChapterFour.TaxCalculator;
import java.util.Scanner;

public class TaxCalculator {
    private String name;
    private double earnings;
    private double taxAmount;
    private double annualTax;

    public TaxCalculator (String name, double earnings){
        this.name= name;
        this.earnings = earnings;
        taxCalculate();

    }

    public void setName(String name){
        this.name = name;
    }
    public String getName (){
        return this.name;
    }
    public void setEarnings(double earnings){
        this.earnings= earnings;
    }
    public double getEarnings (){
        return this.earnings;
    }
    public double getTaxAmount(){
        return this.taxAmount;
    }

    public void taxCalculate(){
        if (earnings <= 30000){
           this.taxAmount = earnings * 0.15;
        }
        else{
            this.taxAmount = (30000 * 0.15) + ((earnings - 30000) * 0.20);
        }
        annualTax = taxAmount * 12;
    }



    public double getTotalTax(){
        return annualTax;
    }

}
