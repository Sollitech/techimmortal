import java.util.Scanner;

public class Person {
    private String firstName;
    private int age;
    private String email;


    public void setFirstName(String firstName) {
        Scanner scanner = new Scanner(System.in);
        this.firstName = firstName;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setAge(int age){
        this.age= age;
    }

    public int getAge(){
        return this.age;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public String getEmail(){
        return this.email;
    }

}