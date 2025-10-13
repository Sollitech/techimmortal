package ChapterFour.MultiplicationTable;

public class MultiplicationTable {
    public static void main(String[] args) {
        int number =1;
        int multiplier = 1;
        while(multiplier <= 12){
            number = 1;
            while(number <= 12){

                System.out.printf("%d x %-2d = %-4d |",  number,multiplier, number * multiplier );
                number++;
            }
            multiplier++;
            System.out.println();

        }
    }
}
