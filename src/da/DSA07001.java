package da;

import java.util.Scanner;
import java.util.Stack;

public class DSA07001 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> nx = new Stack<>();
        while (sc.hasNext()) {
            String lenh = sc.next();
            if (lenh.equals("push")) {
                int gt = sc.nextInt();
                nx.push(gt);
            } else if (lenh.equals("pop")) {
                if (!nx.isEmpty()) {
                    nx.pop();
                }
            } else if (lenh.equals("show")) {
                if (nx.isEmpty()) {
                    System.out.println("empty");
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < nx.size(); i++) {
                        if (i > 0) {
                            sb.append(" ");
                        }
                        sb.append(nx.get(i));
                    }
                    System.out.println(sb);
                }
            }
        }
    }
}
