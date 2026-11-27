package da;

import java.util.Scanner;
import java.util.Stack;

public class DSA07002 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int soTv = sc.nextInt();
        Stack<Integer> nx = new Stack<>();
        StringBuilder sb = new StringBuilder();
        while (soTv-- > 0) {
            String lenh = sc.next();
            if (lenh.equals("PUSH")) {
                int gt = sc.nextInt();
                nx.push(gt);
            } else if (lenh.equals("POP")) {
                if (!nx.isEmpty()) {
                    nx.pop();
                }
            } else if (lenh.equals("PRINT")) {
                if (nx.isEmpty()) {
                    sb.append("NONE\n");
                } else {
                    sb.append(nx.peek()).append("\n");
                }
            }
        }
        System.out.print(sb);
    }
}
