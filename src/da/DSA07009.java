package da;

import java.util.Scanner;
import java.util.Stack;

public class DSA07009 {
    static boolean laToanTu(char kyTu) {
        return kyTu == '+' || kyTu == '-' || kyTu == '*' || kyTu == '/' || kyTu == '^' || kyTu == '%';
    }

    static String bienDoi(String xau) {
        Stack<String> nx = new Stack<>();
        for (int i = xau.length() - 1; i >= 0; i--) {
            char kyTu = xau.charAt(i);
            if (laToanTu(kyTu)) {
                String v1 = nx.pop();
                String v2 = nx.pop();
                nx.push("(" + v1 + kyTu + v2 + ")");
            } else {
                nx.push(String.valueOf(kyTu));
            }
        }
        return nx.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soTest = sc.nextInt();
        while (soTest-- > 0) {
            String xau = sc.next();
            System.out.println(bienDoi(xau));
        }
    }
}
