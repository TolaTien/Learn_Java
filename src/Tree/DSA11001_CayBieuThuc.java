package Tree;

import java.util.*;

/*
 * BÀI: DSA11001 - CÂY BIỂU THỨC 1
 * Dạng bài: Cây biểu thức (Expression Tree) sử dụng Stack.
 *
 * Đề bài tóm tắt:
 *   Cho một biểu thức dạng hậu tố (Postfix) gồm các toán hạng (chữ cái a..z)
 *   và các toán tử (+, -, *, /).
 *   Hãy dựng cây biểu thức tương ứng và in ra biểu thức trung tố (Inorder) của cây.
 *
 * Ý tưởng:
 *   - Duyệt từng ký tự c của xâu hậu tố từ trái sang phải:
 *       + Nếu c là toán hạng (chữ cái): tạo Node(c) và đẩy vào Stack.
 *       + Nếu c là toán tử (+, -, *, /):
 *           Pop 2 nút trên đỉnh Stack:
 *             - Nút pop TRƯỚC là con PHẢI (right)
 *             - Nút pop SAU là con TRÁI (left)
 *           Tạo nút mới chứa toán tử c, gắn left và right rồi đẩy lại vào Stack.
 *   - Cuối cùng, phần tử duy nhất còn lại trong Stack chính là gốc của cây biểu thức.
 *   - Duyệt Inorder (Trái -> Gốc -> Phải) để thu được biểu thức trung tố.
 *
 * Ví dụ Input:
 *   2
 *   ab+ef*g*-
 *   wlrb+-*
 * Ví dụ Output:
 *   a+b-e*f*g
 *   w*l-r+b
 */
public class DSA11001_CayBieuThuc {

    static class Node {
        char val;
        Node left, right;

        Node(char val) {
            this.val = val;
        }
    }

    static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    // Duyệt Inorder (Trái -> Gốc -> Phải) để in ra biểu thức trung tố
    static void inorder(Node root, StringBuilder sb) {
        if (root == null) return;
        inorder(root.left, sb);
        sb.append(root.val);
        inorder(root.right, sb);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            String postfix = sc.next();
            Stack<Node> st = new Stack<>();

            for (int i = 0; i < postfix.length(); i++) {
                char c = postfix.charAt(i);
                Node node = new Node(c);

                if (isOperator(c)) {
                    // Lưu ý thứ tự pop: pop trước làm con PHẢI, pop sau làm con TRÁI
                    node.right = st.pop();
                    node.left = st.pop();
                }
                st.push(node);
            }

            Node root = st.pop(); // Gốc của cây biểu thức
            StringBuilder sb = new StringBuilder();
            inorder(root, sb);
            System.out.println(sb.toString());
        }
    }
}
