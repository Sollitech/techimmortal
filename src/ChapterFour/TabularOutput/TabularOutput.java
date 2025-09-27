package ChapterFour.TabularOutput;

public class TabularOutput {
    public static void main(String[] args){
        int counter = 1;
        int x = 1;

        System.out.println("Tabular loop");
        while(x <= 5){
            int n = x;
            int n2 = x * x;
            int n3 = x * x * x;
            int n4 = x * x * x * x;

            x++;
            System.out.printf("%7d%7d%7d%7d%n", n, n2, n3,n4);


        }

    }

}
