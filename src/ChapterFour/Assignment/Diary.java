package ChapterFour.Assignment;

public class Diary {

    private String lastEntry;
    private String writeEntry;
    private String readEntry;

 public void setWriteEntry( String writeEntry){
     lastEntry = writeEntry;
 }

 public String getLastEntry(){

     if(lastEntry == null ){
         System.out.println("No Entry yet");
     }
     return lastEntry;
 }

    public String getReadEntry(){
        return readEntry ;
    }
}
