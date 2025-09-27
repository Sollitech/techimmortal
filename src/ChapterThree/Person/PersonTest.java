import java.util.Scanner;
public class PersonTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Person person = new Person();

        System.out.print("Name: ");
        String name = scanner.nextLine();
        person.setFirstName(name);

        System.out.print("Age: ");
        int age = scanner.nextInt();
        person.setAge(age);

        scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();
        person.setEmail(email);


        System.out.print("Your name is "  + person.getFirstName() +
                " " + "Your age is " + person.getAge() +
                " and your email address is " + person.getEmail() );
    }

}
