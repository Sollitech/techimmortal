package ChapterFive.CompoundInterest;
import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {



        int count = 1;
        while(count <= 5) {
        String name;

        Scanner input = new Scanner(System.in);
        System.out.println("Kindly input your name:");
        name = input.nextLine();
        System.out.printf("%s,%s%n", "Welcome", name);
        System.out.println("What is your principal:");
        double principal = input.nextDouble();
        System.out.println("Input your interest rate");
        double intRate = input.nextDouble();
        double interestRate = intRate/100;


        System.out.printf("%3s%3s%.1f%3s%n",name, " Below are your deposited interest of ",intRate, " % for 10years");


        System.out.printf("%4s%20s%n", "Year", "Amount Deposited");

                for (int year = 1; year <= 10; year++) {
                    double amount = principal * Math.pow(1 + interestRate, year);
                    System.out.printf("%4d%,20.2f%n", year, amount);
                }
                count++;
            }
    }

    }


