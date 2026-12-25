package Stack;

import java.util.*;

public class EvalInfix {
    // Độ ưu tiên của toán tử
    static int priority(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    // Thực hiện 1 phép tính trên đỉnh 2 stack
    static void applyOp(Deque<Integer> values, Deque<Character> ops) {
        char op = ops.pop();
        int b = values.pop(); // Số bên phải
        int a = values.pop(); // Số bên trái
        switch (op) {
            case '+': values.push(a + b); break;
            case '-': values.push(a - b); break;
            case '*': values.push(a * b); break;
            case '/': values.push(a / b); break;
        }
    }

    static int evalInfix(String s) {
        Deque<Integer> values = new ArrayDeque<>();
        Deque<Character> ops = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            // Bỏ qua khoảng trắng
            if (c == ' ') continue;

            // Nếu là số (hỗ trợ cả số có nhiều chữ số)
            if (Character.isDigit(c)) {
                int num = 0;
                while (i < s.length() && Character.isDigit(s.charAt(i))) {
                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }
                i--; // Lùi lại 1 bước để vòng for không bỏ sót ký tự tiếp theo
                values.push(num);
            }
            // Nếu là ngoặc mở
            else if (c == '(') {
                ops.push(c);
            }
            // Nếu là ngoặc đóng: tính đến khi gặp '('
            else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    applyOp(values, ops);
                }
                ops.pop(); // Bỏ dấu '('
            }
            // Nếu là toán tử +, -, *, /
            else if (c == '+' || c == '-' || c == '*' || c == '/') {
                while (!ops.isEmpty() && priority(ops.peek()) >= priority(c)) {
                    applyOp(values, ops);
                }
                ops.push(c);
            }
        }

        // Tính nốt các phép tính còn lại trong stack
        while (!ops.isEmpty()) {
            applyOp(values, ops);
        }

        return values.pop();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextLine()) {
            String expr = sc.nextLine();
            System.out.println(evalInfix(expr));
        }
        sc.close();
    }
}
