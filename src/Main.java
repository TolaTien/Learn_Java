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
        // Thử ghép '6' trước (nếu chưa có 3 số 6 liên tiếp ở cuối)
        if (!s.endsWith("666")) {
            solve(s + "6");
        }
        // Thử ghép '8' sau (nếu ký tự cuối không phải '8')
        if (!s.endsWith("8")) {
            solve(s + "8");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        solve("8"); // Chữ số đầu tiên luôn là 8
    }
}