package ChapterFive.DiamonPrinting;

public class DiamondPrinting {
    public static void main(String[] args) {
        int number = 5;
        int count1 = 1;

        while (count1 <= number){
            int count2 = number - count1;
            int count3 = 2 * count1 - 1;

            int uCount1 =1;
            while(uCount1 <= count2) {
                
                System.out.print(" ");
                uCount1++;
            }
                    int uCount2 = 1;
                while (uCount2 <= count3) {
                    System.out.print("*");
                    uCount2++;
                }

            System.out.println();
            count1++;
        }


        int dCount1 =  number - 1;
        while(  dCount1 >= 1){
            int dCount2 = number - dCount1;
            int dCount3 = 2 * dCount1 - 1;

            int dc1 =1;
            while( dCount2 >= dc1){
                System.out.print(" ");
                dc1++;
            }

            int dc2 = 1;

            while(dCount3 >= dc2){
                System.out.print("*");
                dc2++;
            }
            System.out.println();
            dCount1--;



        }





    }
}
