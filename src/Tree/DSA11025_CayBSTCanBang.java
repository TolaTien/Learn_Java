package Tree;

import java.util.*;

/*
 * BÀI: DSA11025 - CÂY NHỊ PHÂN TÌM KIẾM CÂN BẰNG 2
 * Dạng bài: Cây nhị phân tìm kiếm (BST) & Dựng BST cân bằng từ mảng.
 *
 * Đề bài tóm tắt:
 *   Cho mảng A[] gồm N số nguyên khác nhau.
 *   Hãy xây dựng một cây nhị phân tìm kiếm (BST) CÂN BẰNG (chiều cao nhỏ nhất)
 *   từ mảng A[], sau đó in ra phép duyệt Preorder (Gốc - Trái - Phải) của cây.
 *   (Quy ước: khi mảng có số phần tử chẵn, chọn phần tử giữa bên trái mid = (l + r) / 2 làm gốc).
 *
 * Ý tưởng:
 *   - Tính chất BST: Inorder của BST là một dãy tăng dần.
 *   - Bước 1: Sắp xếp mảng A[] tăng dần.
 *   - Bước 2: Chia để trị trên đoạn [l, r]:
 *       + Chọn phần tử ở giữa mid = (l + r) / 2 làm gốc -> đảm bảo 2 nhánh trái/phải
 *         chênh lệch nhau tối đa 1 nút (cân bằng tuyệt đối).
 *       + Đệ quy dựng cây con trái từ [l, mid - 1].
 *       + Đệ quy dựng cây con phải từ [mid + 1, r].
 *   - Bước 3: Duyệt Preorder cây vừa dựng (hoặc in ngay trong lúc chia để trị).
 *
 * Ví dụ Input:
 *   2
 *   11
 *   40 28 45 38 33 15 25 20 23 35 30
 *   10
 *   1 2 3 4 5 6 7 8 9 10
 * Ví dụ Output:
 *   30 23 15 20 25 28 38 33 35 40 45
 *   5 2 1 3 4 8 6 7 9 10
 */
public class DSA11025_CayBSTCanBang {

    static class Node {
        int val;
        Node left, right;

        Node(int val) {
            this.val = val;
        }
    }

    // Dựng BST cân bằng từ mảng đã sắp xếp trong đoạn [l, r]
    static Node buildBalancedBST(int[] a, int l, int r) {
        if (l > r) return null;

        int mid = (l + r) / 2;           // Chọn phần tử giữa làm gốc
        Node root = new Node(a[mid]);
        root.left = buildBalancedBST(a, l, mid - 1);  // Nửa trái nhỏ hơn root
        root.right = buildBalancedBST(a, mid + 1, r); // Nửa phải lớn hơn root
        return root;
    }

    // Duyệt Preorder (Gốc -> Trái -> Phải)
    static void preorder(Node root, StringBuilder sb) {
        if (root == null) return;
        sb.append(root.val).append(" ");
        preorder(root.left, sb);
        preorder(root.right, sb);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            // Bước 1: Sắp xếp mảng tăng dần để đảm bảo tính chất BST
            Arrays.sort(a);

            // Bước 2: Dựng cây BST cân bằng
            Node root = buildBalancedBST(a, 0, n - 1);

            // Bước 3: Duyệt Preorder và in kết quả
            StringBuilder sb = new StringBuilder();
            preorder(root, sb);
            System.out.println(sb.toString().trim());
        }
    }
}
