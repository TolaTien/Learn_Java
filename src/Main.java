import java.util.Scanner;

public class Main {
    static int n;

    static void solve(String s) {
        if (s.length() == n) {
            if (s.endsWith("6")) {
                System.out.println(s);
            }
            return;
        }
        if (!s.endsWith("666")) {
            solve(s + "6");
        }
        if (!s.endsWith("8")) {
            solve(s + "8");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        solve("8");
    }
}