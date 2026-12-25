package Tree;

import java.util.*;

/*
 * BÀI: DSA11003 - DUYỆT CÂY 1 (KHÔI PHỤC POSTORDER TỪ INORDER & PREORDER)
 * Dạng bài: Khôi phục cây nhị phân từ 2 phép duyệt.
 *
 * Đề bài tóm tắt:
 *   Cho phép duyệt Inorder (Trái - Gốc - Phải) và Preorder (Gốc - Trái - Phải)
 *   của cùng một cây nhị phân gồm N nút (các giá trị đôi một khác nhau).
 *   Hãy in ra phép duyệt Postorder (Trái - Phải - Gốc) của cây đó.
 *
 * Ý tưởng:
 *   - Phần tử đầu tiên của đoạn Preorder luôn là GỐC của cây con hiện tại.
 *   - Tìm vị trí gốc này trong mảng Inorder (dùng HashMap để tra cứu O(1)):
 *       + Bên trái vị trí đó trong Inorder là toàn bộ cây con TRÁI.
 *       + Bên phải vị trí đó trong Inorder là toàn bộ cây con PHẢI.
 *   - Đệ quy xử lý cây con trái -> cây con phải -> cuối cùng in ra gốc (Postorder).
 *   - Không cần tạo Node thật, chỉ cần chia khoảng chỉ số để in trực tiếp.
 *
 * Ví dụ Input:
 *   1
 *   6
 *   4 2 5 1 3 6
 *   1 2 4 5 3 6
 * Ví dụ Output:
 *   4 5 2 6 3 1
 */
public class DSA11003_DuyetCayTuInorderPreorder {

    static int[] preorder;
    static Map<Integer, Integer> inorderPos; // Lưu vị trí của mỗi giá trị trong mảng Inorder
    static int preIdx;                       // Con trỏ duyệt dần trên mảng Preorder
    static StringBuilder sb;

    // Xây dựng và in Postorder cho cây con ứng với đoạn [inL, inR] trong Inorder
    static void buildPostorder(int inL, int inR) {
        if (inL > inR) return; // Đoạn rỗng -> cây con rỗng

        // Lấy gốc hiện tại từ Preorder và tăng con trỏ sang phần tử tiếp theo
        int rootVal = preorder[preIdx++];
        // Tìm vị trí của gốc trong Inorder để chia đôi 2 nhánh trái - phải
        int mid = inorderPos.get(rootVal);

        // Thứ tự Postorder: Trái -> Phải -> Gốc
        // Lưu ý: PHẢI gọi nhánh trái trước nhánh phải vì Preorder duyệt Trái trước Phải
        buildPostorder(inL, mid - 1);
        buildPostorder(mid + 1, inR);
        sb.append(rootVal).append(" ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            inorderPos = new HashMap<>();
            preorder = new int[n];

            // Đọc mảng Inorder và lưu chỉ số vào HashMap
            for (int i = 0; i < n; i++) {
                int val = sc.nextInt();
                inorderPos.put(val, i);
            }

            // Đọc mảng Preorder
            for (int i = 0; i < n; i++) {
                preorder[i] = sc.nextInt();
            }

            preIdx = 0;
            sb = new StringBuilder();
            buildPostorder(0, n - 1);
            System.out.println(sb.toString().trim());
        }
    }
}
