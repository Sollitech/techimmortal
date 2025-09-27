package ChapterFour.TaxCalculator;

import java.util.Scanner;

public class TaxCalculatorTest {

    public static void main(String[] args) {



        Scanner input = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = input.next();
        System.out.println("Enter our monthly earnings:");
        double earnings = input.nextDouble();

        TaxCalculator taxPayer1 = new TaxCalculator(name,earnings);

        System.out.printf("%s your payable tax is %.2f%n", taxPayer1.getName(), taxPayer1.getTaxAmount());
        System.out.printf("%s your annual payable tax is %.2f%n", taxPayer1.getName(), taxPayer1.getTotalTax());

    }


}
