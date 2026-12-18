import java.util.Scanner;

public class Task7 {
    static int calls = 0;

    static void gen(int n, String s) {
        calls++;
        if (n < 0) return;
        if (s.length() == n) {
            System.out.println(s);
            return;
        }
        gen(n, s + "0");
        gen(n, s + "1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        gen(n, "");
        System.out.println("calls: " + calls);
    }
}