package ChapterFive.SwitchPractice;
import java.util.Scanner;
public class SwitchPractice {
    public static void  main(String[] args){
        Scanner input = new Scanner(System.in);
        while(true){
            System.out.println("""
                    What will you like to order from our menu list?
                    1. Fried Rice and Chicken
                    2. Spaghetti and beef
                    3. Jollof rice and Chicken
                    """);
            int order = input.nextInt();
            switch (order){
                case 1 :
                    System.out.println("Your order of Fried rice and chicken has been received");
                    break;
                case 2:
                    System.out.println("Your order of Spaghetti and beef has been received");
                    break;
                case 3:
                    System.out.println("Your order of Jollof rice and chicken has been received");

                    break;

                default:
                    System.out.println("The selected item is not on the menu list");


            }
            input.nextLine();

            System.out.println("Will you like to place another order? Yes or No");
            String response = input.nextLine();
            if (response.equalsIgnoreCase("No")){
                break;
            }
        }




    }

}
