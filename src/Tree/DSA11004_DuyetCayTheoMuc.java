package Tree;

import java.util.*;

/*
 * BÀI: DSA11004 - DUYỆT CÂY THEO MỨC (LEVEL ORDER TRAVERSAL)
 * Dạng bài: Dựng cây từ danh sách cạnh (u, v, L/R) + Duyệt BFS theo mức.
 *
 * Đề bài tóm tắt:
 *   Cho T bộ test. Mỗi test gồm N cạnh mô tả cây nhị phân, mỗi cạnh có dạng (u, v, dir):
 *   - u: giá trị nút cha
 *   - v: giá trị nút con
 *   - dir: 'L' nếu v là con trái của u, 'R' nếu v là con phải của u.
 *   Hãy in ra thứ tự duyệt cây theo từng mức (từ trên xuống dưới, từ trái sang phải).
 *
 * Ví dụ Input:
 *   2
 *   2
 *   1 2 R 1 3 L
 *   4
 *   10 20 L 10 30 R 20 40 L 20 60 R
 * Ví dụ Output:
 *   1 3 2
 *   10 20 30 40 60
 */
public class DSA11004_DuyetCayTheoMuc {

    // Cấu trúc 1 nút của cây nhị phân
    static class Node {
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
        }
    }

    // Duyệt cây theo mức (BFS) sử dụng hàng đợi Queue
    static void levelOrder(Node root) {
        if (root == null) return;

        Queue<Node> q = new LinkedList<>();
        StringBuilder sb = new StringBuilder();
        q.add(root); // Đưa nút gốc vào hàng đợi

        while (!q.isEmpty()) {
            Node cur = q.poll(); // Lấy nút ở đầu hàng đợi ra xử lý
            sb.append(cur.val).append(" ");

            // Đẩy lần lượt con trái rồi con phải vào cuối hàng đợi
            if (cur.left != null) q.add(cur.left);
            if (cur.right != null) q.add(cur.right);
        }

        System.out.println(sb.toString().trim());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt(); // Số lượng cạnh

            // Dùng HashMap ánh xạ giá trị -> Node để tìm nút cha u trong O(1)
            Map<Integer, Node> map = new HashMap<>();
            Node root = null;

            for (int i = 0; i < n; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                char dir = sc.next().charAt(0);

                // Nếu nút u chưa tồn tại trong map thì tạo mới
                Node parent = map.get(u);
                if (parent == null) {
                    parent = new Node(u);
                    map.put(u, parent);
                    // Cạnh đầu tiên luôn có u là gốc của cây
                    if (root == null) root = parent;
                }

                // Tạo nút con v và lưu vào map để các cạnh sau có thể gắn con cho v
                Node child = map.getOrDefault(v, new Node(v));
                map.put(v, child);

                // Gắn v vào bên trái hoặc bên phải của u
                if (dir == 'L') parent.left = child;
                else parent.right = child;
            }

            levelOrder(root);
        }
    }
}
