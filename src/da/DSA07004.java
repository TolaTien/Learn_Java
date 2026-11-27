package da;

import java.util.Scanner;
import java.util.Stack;

public class DSA07004 {
    static int demDoiChieu(String xau) {
        Stack<Character> nx = new Stack<>();
        for (int i = 0; i < xau.length(); i++) {
            char kyTu = xau.charAt(i);
            if (kyTu == '(') {
                nx.push(kyTu);
            } else {
                if (!nx.isEmpty() && nx.peek() == '(') {
                    nx.pop();
                } else {
                    nx.push(kyTu);
                }
            }
        }
        int mo = 0;
        int dong = 0;
        while (!nx.isEmpty()) {
            if (nx.pop() == '(') {
                mo++;
            } else {
                dong++;
            }
        }
        return mo / 2 + dong / 2 + (mo % 2) * 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soTest = sc.nextInt();
        while (soTest-- > 0) {
            String xau = sc.next();
            System.out.println(demDoiChieu(xau));
        }
    }
}
