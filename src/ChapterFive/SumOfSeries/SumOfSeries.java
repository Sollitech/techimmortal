package ChapterFive.SumOfSeries;

public class SumOfSeries {
    public static void main(String[] args) {System.out.printf("%-10s%-10s%-10s%n", "n", "Sum","Product");

        int number =1;
        int sum = 0;
        long product = 1L;
        while(number <= 100){
                sum += number;
                product *= number;
            System.out.printf("%-10d%-10d%-10d%n", number, sum, product);
           number++;
        }
    }
}
