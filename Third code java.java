import java.util.Scanner;

public class Task3 {
    static long callsSlow = 0;
    static long callsFast = 0;

    static long powSlow(long a, long n, long m) {
        callsSlow++;
        if (m == 1) return 0;
        if (n == 0) return 1;
        return ((a % m) * powSlow(a, n - 1, m)) % m;
    }

    static long powFast(long a, long n, long m) {
        callsFast++;
        if (m == 1) return 0;
        if (n == 0) return 1;
        long half = powFast(a, n / 2, m);
        long res = (half * half) % m;
        if (n % 2 == 1) {
            res = (res * (a % m)) % m;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();
        if (n < 0 || m <= 0) {
            System.out.println("Wrong input");
            return;
        }
        System.out.println("slow: " + powSlow(a, n, m) + " calls: " + callsSlow);
        System.out.println("fast: " + powFast(a, n, m) + " calls: " + callsFast);
    }
}