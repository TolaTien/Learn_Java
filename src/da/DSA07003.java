package da;

import java.util.Scanner;
import java.util.Stack;

public class DSA07003 {
    static boolean laToanTu(char kyTu) {
        return kyTu == '+' || kyTu == '-' || kyTu == '*' || kyTu == '/' || kyTu == '^';
    }

    static boolean kiemTraDuThua(String xau) {
        Stack<Character> nx = new Stack<>();
        for (int i = 0; i < xau.length(); i++) {
            char kyTu = xau.charAt(i);
            if (kyTu == ')') {
                boolean duThua = true;
                while (!nx.isEmpty() && nx.peek() != '(') {
                    char dinh = nx.pop();
                    if (laToanTu(dinh)) {
                        duThua = false;
                    }
                }
                if (!nx.isEmpty()) {
                    nx.pop();
                }
                if (duThua) {
                    return true;
                }
            } else {
                nx.push(kyTu);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soTest = Integer.parseInt(sc.nextLine().trim());
        while (soTest-- > 0) {
            String xau = sc.nextLine();
            while (xau.trim().isEmpty() && sc.hasNextLine()) {
                xau = sc.nextLine();
            }
            System.out.println(kiemTraDuThua(xau) ? "Yes" : "No");
        }
    }
}
