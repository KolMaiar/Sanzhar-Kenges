import java.util.Scanner;

public class Task1 {
    static int calls = 0;

    static long sumDigits(long n, int b) {
        calls++;
        if (n < 0) n = -n;
        if (n < b) return n;
        return n % b + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int b = sc.nextInt();
        if (b < 2) {
            System.out.println("Wrong base");
            return;
        }
        System.out.println(sumDigits(n, b) + " (calls: " + calls + ")");
    }
}