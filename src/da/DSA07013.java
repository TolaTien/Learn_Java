package da;

import java.util.Scanner;
import java.util.Stack;

public class DSA07013 {
    static int tinhToan(int so1, int so2, char kyTu) {
        if (kyTu == '+') {
            return so1 + so2;
        }
        if (kyTu == '-') {
            return so1 - so2;
        }
        if (kyTu == '*') {
            return so1 * so2;
        }
        if (kyTu == '/') {
            return so1 / so2;
        }
        if (kyTu == '%') {
            return so1 % so2;
        }
        return (int) Math.pow(so1, so2);
    }

    static int tinhGiaTri(String xau) {
        Stack<Integer> nx = new Stack<>();
        for (int i = 0; i < xau.length(); i++) {
            char kyTu = xau.charAt(i);
            if (Character.isDigit(kyTu)) {
                nx.push(kyTu - '0');
            } else {
                int so2 = nx.pop();
                int so1 = nx.pop();
                nx.push(tinhToan(so1, so2, kyTu));
            }
        }
        return nx.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soTest = sc.nextInt();
        while (soTest-- > 0) {
            String xau = sc.next();
            System.out.println(tinhGiaTri(xau));
        }
    }
}
