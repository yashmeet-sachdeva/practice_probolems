import java.util.Scanner;

public class SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        for(int i=0;i<10;i++) arr[i] = sc.nextInt();

        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for(int n : arr) {
            if(n > first) {
                second = first;
                first = n;
            } else if(n > second && n != first) {
                second = n;
            }
        }
        System.out.println("Second Largest = " + second);
        sc.close();
    }
}
