import java.util.Scanner;

public class DivisibleCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        String result = (num % 3 == 0 && num % 5 == 0) ? "Divisible by 3 and 5" : "Not divisible";
        System.out.println(result);
        sc.close();
    }
}
