import java.util.Scanner;

public class Analysis{
 public static void main(String[] args) {
      int passess = 0;
      int failures = 0;
      int studentCounter = 1;

      Scanner input = new Scanner(System.in);

      while(studentCounter <= 10){
          System.out.println("Enter the nextt exam result. (1 for pass or 2 for fail) :");
          int examResult = input.nextInt();
          if(examResult == 1){
              passess += 1;
          }
          else{
              failures +=1;
          }
          studentCounter ++;




      }
     System.out.printf("%d Passed %n%d Failed %n", passess, failures);
     if(passess >= 8){
         System.out.print ("Bonus to instructor");
     }
     else{
         System.out.println("No Bonus for Instructor");
     }
    }
}