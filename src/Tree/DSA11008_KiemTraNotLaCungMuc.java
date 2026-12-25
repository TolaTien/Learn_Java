package Tree;

import java.util.*;

/*
 * BÀI: DSA11008 - KIỂM TRA NÚT LÁ (CÙNG MỨC)
 * Dạng bài: Kiểm tra tính chất trên cây bằng DFS Top-down (truyền tham số level).
 *
 * Đề bài tóm tắt:
 *   Cho cây nhị phân gồm N cạnh (u, v, L/R).
 *   Kiểm tra xem TẤT CẢ các nút lá của cây có nằm trên cùng một mức hay không.
 *   In ra 1 nếu đúng, 0 nếu sai.
 *
 * Ý tưởng:
 *   - Duyệt DFS từ gốc với mức ban đầu level = 0.
 *   - Khi gặp một nút lá (left == null && right == null):
 *       + Nếu là nút lá đầu tiên gặp: lưu mức của nó vào leafLevel.
 *       + Nếu đã có leafLevel trước đó: so sánh level hiện tại với leafLevel.
 *         Chỉ cần có 1 nút lá khác mức -> kết luận sai (trả về false).
 *
 * Ví dụ Input:
 *   2
 *   2
 *   1 2 R 1 3 L
 *   4
 *   10 20 L 10 30 R 20 40 L 20 60 R
 * Ví dụ Output:
 *   1
 *   0
 */
public class DSA11008_KiemTraNotLaCungMuc {

    static class Node {
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
        }
    }

    static int leafLevel; // Lưu mức của nút lá đầu tiên tìm thấy

    // DFS kiểm tra mọi nút lá có cùng mức hay không
    static boolean checkLeafLevel(Node root, int level) {
        if (root == null) return true;

        // Kiểm tra xem nút hiện tại có phải nút lá không
        if (root.left == null && root.right == null) {
            if (leafLevel == -1) {
                leafLevel = level; // Ghi nhận mức chuẩn từ lá đầu tiên
                return true;
            }
            return level == leafLevel; // So sánh với mức chuẩn
        }

        // Cả nhánh trái và nhánh phải đều phải thỏa mãn
        return checkLeafLevel(root.left, level + 1)
                && checkLeafLevel(root.right, level + 1);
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

            leafLevel = -1; // Reset cho mỗi bộ test
            System.out.println(checkLeafLevel(root, 0) ? 1 : 0);
        }
    }
}
