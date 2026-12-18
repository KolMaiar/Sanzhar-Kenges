import java.util.Scanner;

public class Task2 {
    static int calls = 0;

    static int findMax(int[] a, int i) {
        calls++;
        if (i == a.length - 1) return a[i];
        int m = findMax(a, i + 1);
        if (a[i] > m) return a[i];
        return m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Empty array");
            return;
        }
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.println(findMax(a, 0) + " (calls: " + calls + ")");
    }
}