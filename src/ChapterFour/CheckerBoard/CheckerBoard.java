package ChapterFour.CheckerBoard;

public class CheckerBoard {
    public static void main(String[] args) {
      int asterisk = 1;

      while(asterisk <= 8){
          int baseAsterisk=1;
          int anotherAsterisk = 1;


          if(asterisk % 2 == 0){
              System.out.print(" ");

          }

          while(anotherAsterisk < 8){

              System.out.print("* ");
              anotherAsterisk++;
          }

          System.out.println();
          asterisk++;
      }
    }
}
