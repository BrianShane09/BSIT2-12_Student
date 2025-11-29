import java.util.Scanner;

public class StudentName{
    public static void main {
        Scanner scanner = new scanner(System.in);

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextLine();

        System.out.print("Name: " + name);
        System.out.print("Age: " + age);

        scanner.close();
    }

}