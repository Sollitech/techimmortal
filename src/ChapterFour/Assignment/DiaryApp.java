package ChapterFour.Assignment;
import java.util.Scanner;

public class DiaryApp {
    public static void main(String[] args) {
        int exit =3;
        Diary DiaryApp = new Diary();
        Scanner input = new Scanner(System.in);
        System.out.println("""
                
                =======================================
                             My Simple Diary
                =======================================
                
                
                """

        );
        System.out.printf("%d.%s%n %d.%s%n %d.%s%n ",1, "Write new entry", 2, "View last entry", 3, "Exit" );





        while(true){

            System.out.println("Choose an option");
            int response = input.nextInt();


            if(response==1){
                System.out.println("Enter your Diary entry:");
                input.nextLine();
                String inputtedEntry = input.nextLine();
                DiaryApp.setWriteEntry(inputtedEntry);
                System.out.println("Saved successfully");

            } else if (response ==2) {
                System.out.println(DiaryApp.getLastEntry());

            }
            else if (response == 3){
                System.out.println("Exiting.....");
                break;

            }










        }



    }
}
