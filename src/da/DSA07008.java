package da;

import java.util.Scanner;
import java.util.Stack;

public class DSA07008 {
    static int uuTien(char kyTu) {
        if (kyTu == '^') {
            return 3;
        }
        if (kyTu == '*' || kyTu == '/') {
            return 2;
        }
        if (kyTu == '+' || kyTu == '-') {
            return 1;
        }
        return 0;
    }

    static String bienDoi(String xau) {
        StringBuilder sb = new StringBuilder();
        Stack<Character> nx = new Stack<>();
        for (int i = 0; i < xau.length(); i++) {
            char kyTu = xau.charAt(i);
            if (Character.isLetterOrDigit(kyTu)) {
                sb.append(kyTu);
            } else if (kyTu == '(') {
                nx.push(kyTu);
            } else if (kyTu == ')') {
                while (!nx.isEmpty() && nx.peek() != '(') {
                    sb.append(nx.pop());
                }
                if (!nx.isEmpty() && nx.peek() == '(') {
                    nx.pop();
                }
            } else if (uuTien(kyTu) > 0) {
                while (!nx.isEmpty() && uuTien(nx.peek()) >= uuTien(kyTu)) {
                    sb.append(nx.pop());
                }
                nx.push(kyTu);
            }
        }
        while (!nx.isEmpty()) {
            char dinh = nx.pop();
            if (dinh != '(') {
                sb.append(dinh);
            }
        }
        return sb.toString();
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
