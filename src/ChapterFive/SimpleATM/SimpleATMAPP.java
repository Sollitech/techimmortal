package ChapterFive.SimpleATM;

import java.util.Scanner;

public class SimpleATMAPP {
    public static void main(String[] args) {

        double withdraw = 0;
        double deposit = 0;
        double balance =+  deposit;



        Scanner input = new Scanner(System.in);
        System.out.println("""
                =====================================
                Welcome to DAVELI BANK PLC....
                Please, slot in your card. 
                ====================================
                1. Check your Balance
                2. Deposit Money
                3. Withdraw Money
                4. Exit
                
                """);

        while(true){

            System.out.println("Select an option:");
            int option = input.nextInt();

            if(option == 1){
                System.out.printf("Your account balance is: %.2f%n", balance);
            } else if (option == 2) {
                System.out.print("Enter amount you want to deposit:");
                deposit = input.nextDouble();
                System.out.printf("You have successfully deposited %.2f%n", deposit);
                System.out.printf("Your current balance is %.2f%n", balance += deposit);
            } else if (option == 3) {
                System.out.print("Enter amount you want to withdraw:");
                withdraw = input.nextDouble();

                if(withdraw > balance){
                    System.out.println("Insufficient fund, try again");
                    System.out.printf("Your current account balance is: %.2f%n", balance);

                }else{
                    System.out.println("Your withdrawal was successful");
                    System.out.printf("Your current balance is %.2f%n", balance -= withdraw);
                }


            }  else if (option == 4) {
                System.out.println("""
                        Are you sure you want to exit?:
                        1. confirm
                        2. cancel and continue with other transactions
                       """);
                int decide = input.nextInt();
                if(decide ==1){
                    System.out.println("Goodbye, thank you for banking with us");
                    break;
                }else if(decide == 2){

                }


            }

        }
    }
}
