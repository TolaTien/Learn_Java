package Tree;

import java.util.Scanner;

public class DSA_P213 {
    static void inorder(int[] a, int i, int n){
        if(i >= n) return;
        inorder(a, 2 * i + 1, n);
        System.out.print(a[i] + " ");
        inorder(a, 2 * i + 2, n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            int n = sc.nextInt();
            int[] a = new int[n];
            for(int i = 0; i < n; i++){
                a[i] = sc.nextInt();
            }
            inorder(a, 0, n);
            System.out.println();
        }
    }
}