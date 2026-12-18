import java.util.Scanner;

public class Task6 {
    static int calls = 0;
    static int moves = 0;

    static void hanoi(int n, char from, char helper, char to) {
        calls++;
        if (n <= 0) return;
        hanoi(n - 1, from, to, helper);
        moves++;
        System.out.println("disk " + n + ": " + from + "->" + to);
        hanoi(n - 1, helper, from, to);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        hanoi(n, 'A', 'B', 'C');
        System.out.println("moves: " + moves + ", calls: " + calls);
    }
}