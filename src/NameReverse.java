//Write a program in Java to take first name and last name from user and print both in one line as last name followed by first name

import java.util.Scanner;
public class NameReverse {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        String firstName = scanner.next();

        System.out.print("Enter your last name: ");
        String lastName = scanner.next();

        System.out.println(lastName + " " + firstName);

        scanner.close();
    }
}
