import java.util.Scanner;

public class StopAtSpace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        for(char ch : str.toCharArray()) {
            if(ch == ' ') break;
            System.out.println(ch);
        }
        sc.close();
    }
}
