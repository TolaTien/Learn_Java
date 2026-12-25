package Tree;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Preoder {
    static class Node {
        int data;
        Node left, right;
        Node(int x){
            data = x;
            left = null;
            right = null;
        }
    }
    static void preoder(Node root){
        if(root == null) return;
        System.out.print(root.data + " ");
        preoder(root.left);
        preoder(root.right);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            // HashMap giúp tìm nút cha theo giá trị với tốc độ O(1)
            Map<Integer, Node> map = new HashMap<>();
            Node root = null;

            for (int i = 0; i < n; i++) {
                int u = sc.nextInt();
                int v = sc.nextInt();
                char c = sc.next().charAt(0);

                // Nếu chưa có nút cha u trong map thì tạo mới
                map.putIfAbsent(u, new Node(u));
                Node parent = map.get(u);

                // Cạnh đầu tiên -> u chính là Root của cả cây
                if (i == 0) {
                    root = parent;
                }

                // Tạo nút con v và lưu vào map
                Node child = new Node(v);
                map.put(v, child);

                // Gắn con vào trái hoặc phải theo ký tự c
                if (c == 'L') {
                    parent.left = child;
                } else {
                    parent.right = child;
                }
            }

            preoder(root);
            System.out.println(); // Xuống dòng sau mỗi bộ test
        }
    }
    }

