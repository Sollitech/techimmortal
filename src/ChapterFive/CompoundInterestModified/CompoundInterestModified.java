package ChapterFive.CompoundInterestModified;

import java.util.Scanner;

public class CompoundInterestModified {




        public static void main(String[] args) {


            int count = 1;

            String name;

            Scanner input = new Scanner(System.in);
            System.out.println("Kindly input your name:");
            name = input.nextLine();
            System.out.printf("%s,%s%n", "Welcome", name);
            System.out.println("What is your principal:");
            double principal = input.nextDouble();


            System.out.printf("%3s%3s%n", name, " Below are your deposited interest for 10years");


            System.out.printf("%6s", "year");
            for ( double interest =5; interest <=10; interest++){
                System.out.printf("%16s",interest + "%");
            }
            System.out.println();
                for (int year = 1; year <= 10; year++) {
                    System.out.printf("%6d", year);
                    for ( double interest =5; interest <=10; interest++){
                    double amount = principal * Math.pow(1 + interest/100, year);
                    System.out.printf("%16.2f",  amount);
                }
                System.out.println();

        }



        }

    }

