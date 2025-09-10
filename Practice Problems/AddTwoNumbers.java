
import java.util.Scanner;

public class AddTwoNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter First Number");
        int a = scanner.nextInt();
        System.out.println("Enter Second Number");
        int b = scanner.nextInt();
        int res= a+b;
        System.out.println("Sum of "+a+" and "+b+" is "+res);
        scanner.close();

    }
}
