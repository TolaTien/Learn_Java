package Tree;

import java.util.Scanner;

//public class Preoder {
//
//    static class Node {
//        int data;
//        Node left, right;
//
//        Node(int x) {
//            data = x;
//            left = null;
//            right = null;
//        }
//    }
//
//    // Tìm nút có giá trị u trên cây rồi gắn v vào bên trái (L) hoặc phải (R)
//    static void addEdge(Node root, int u, int v, char c) {
//        if (root == null) return; // Đi hết nhánh mà không thấy -> quay lui
//
//        // Nếu tìm thấy đúng nút cha u -> gắn con v vào rồi dừng
//        if (root.data == u) {
//            if (c == 'L') root.left = new Node(v);
//            else root.right = new Node(v);
//            return;
//        }
//
//        // Chưa thấy u -> tìm tiếp ở cây con trái và cây con phải
//        addEdge(root.left, u, v, c);
//        addEdge(root.right, u, v, c);
//    }
//
//    // Duyệt Preorder: Gốc -> Trái -> Phải
//    static void preorder(Node root) {
//        if (root == null) return;
//        System.out.print(root.data + " ");
//        preorder(root.left);
//        preorder(root.right);
//    }
//
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        int t = sc.nextInt();
//
//        while (t-- > 0) {
//            int n = sc.nextInt();
//            Node root = null;
//
//            for (int i = 0; i < n; i++) {
//                int u = sc.nextInt();
//                int v = sc.nextInt();
//                char c = sc.next().charAt(0);
//
//                // Cạnh đầu tiên -> tạo nút gốc trước
//                if (i == 0) {
//                    root = new Node(u);
//                }
//                // Tìm u trên cây rồi gắn v vào
//                addEdge(root, u, v, c);
//            }
//
//            preorder(root);
//            System.out.println(); // Xuống dòng sau mỗi bộ test
//        }
//    }
//}






public class Preoder {
    static class Node{
        int data;
        Node left, right;
        Node(int x){
            data = x;
            left = null;
            right = null;
        }
    }
    static void addEdge(Node node, int u, int v, char c){
        if(node == null) return;
        if(node.data == u){
            if(c == 'L') node.left = new Node(v);
            else node.right = new Node(v);
            return;
        }
        addEdge(node.left, u, v, c);
        addEdge(node.right, u, v, c);
    }
    static void preorder(Node node){
        if(node == null)return;
        System.out.print(node.data + " ");
        preorder(node.left);
        preorder(node.right);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0){
            int n = sc.nextInt();
            Node node = null;
            for(int i = 0; i < n; i++){
                int u = sc.nextInt();
                int v = sc.nextInt();
                char c = sc.next().charAt(0);
                if(i == 0){
                    node = new Node(u);
                }
                addEdge(node, u, v, c);
            }
            preorder(node);
            System.out.println();
        }
    }
}