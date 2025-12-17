package ChapterFive.TrianglePrintingProgram;

public class TrianglePrintingProgram {
    public static void main(String[] args) {


            for (int i = 1; i <= 10; i++) {
                System.out.print(" ");
                for (int side = 1; side <= i; side++) {
                    System.out.print("*");
                }

                System.out.println();



            }

        for (int i = 10;  i >= 1; i--) {
            System.out.print(" ");
            for (int side = 1; side <= i; side++) {
                System.out.print("*");
            }
            System.out.println();


        }
        for (int i = 10;  i >= 1; i--) {
            System.out.print(" ");

            for (int side = 1; side <= i; side--) {
                System.out.print("*");

            }
            System.out.println();

        }
    }
}
