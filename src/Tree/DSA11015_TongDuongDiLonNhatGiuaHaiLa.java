package Tree;

import java.util.*;

/*
 * BÀI: DSA11015 - TỔNG LỚN NHẤT (ĐƯỜNG ĐI TỪ LÁ ĐẾN LÁ)
 * Dạng bài: Tree DP (DFS Bottom-up) - Đường đi lớn nhất trên cây.
 *
 * Đề bài tóm tắt:
 *   Cho cây nhị phân gồm N cạnh (u, v, L/R), giá trị các nút có thể âm hoặc dương.
 *   Hãy tìm tổng giá trị lớn nhất của đường đi nối từ một nút lá này đến một nút lá khác.
 *
 * Ý tưởng (Tree DP):
 *   - Với mỗi nút u, hàm dfs(u) trả về:
 *       "Tổng lớn nhất của đường đi đi thẳng từ u xuống một nút lá thuộc cây con gốc u".
 *   - Tại nút u:
 *       + Nếu u là nút lá: trả về u.val.
 *       + Nếu u có ĐỦ cả con trái và con phải:
 *           Ta tạo được một đường đi uốn cong từ 1 lá bên trái -> qua u -> tới 1 lá bên phải
 *           với tổng = leftSum + rightSum + u.val.
 *           => Cập nhật ans = max(ans, leftSum + rightSum + u.val).
 *           => Trả về cho nút cha nhánh tốt hơn: u.val + max(leftSum, rightSum).
 *       + Nếu u chỉ có 1 con (trái hoặc phải):
 *           Không thể tạo đường đi lá-đến-lá qua u làm đỉnh cong,
 *           chỉ trả về u.val + nhánh con duy nhất đó.
 *
 * Ví dụ Input:
 *   1
 *   12
 *   -15 5 L -15 6 R 5 -8 L 5 1 R -8 2 L -8 -3 R 6 3 L 6 9 R 9 0 R 0 4 L 0 -1 R -1 10 L
 * Ví dụ Output:
 *   27
 *   (Đường đi: 3 -> 6 -> 9 -> 0 -> -1 -> 10, tổng = 27)
 */
public class DSA11015_TongDuongDiLonNhatGiuaHaiLa {

    static class Node {
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
        }
    }

    static long ans; // Lưu đáp án lớn nhất toàn cục

    // Trả về tổng đường đi lớn nhất từ nút hiện tại xuống 1 nút lá trong cây con của nó
    static long dfs(Node root) {
        if (root == null) return 0;

        // Trường hợp cơ sở: nút lá
        if (root.left == null && root.right == null) {
            return root.val;
        }

        // Nếu chỉ có con trái hoặc chỉ có con phải -> đi thẳng xuống nhánh đó
        if (root.left == null) return root.val + dfs(root.right);
        if (root.right == null) return root.val + dfs(root.left);

        // Nếu có đủ cả 2 con -> có thể nối lá bên trái với lá bên phải qua root
        long leftSum = dfs(root.left);
        long rightSum = dfs(root.right);

        // Cập nhật đường đi lá-đến-lá đi qua root
        ans = Math.max(ans, leftSum + rightSum + root.val);

        // Trả về cho cha nhánh lớn hơn để cha có thể nối tiếp
        return root.val + Math.max(leftSum, rightSum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            Map<Integer, Node> map = new HashMap<>();
            Node root = null;

            for (int i = 0; i < n; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                char dir = sc.next().charAt(0);

                Node parent = map.get(u);
                if (parent == null) {
                    parent = new Node(u);
                    map.put(u, parent);
                    if (root == null) root = parent;
                }

                Node child = map.getOrDefault(v, new Node(v));
                map.put(v, child);

                if (dir == 'L') parent.left = child;
                else parent.right = child;
            }

            ans = Long.MIN_VALUE;
            dfs(root);
            System.out.println(ans);
        }
    }
}
