package Backtracking;

import java.util.Arrays;
import java.util.Scanner;

public class DSA02038 {
    static int k,n;
    static int[] arr, res;
    static void backtrack(int i, int start){
        if(i ==k){
            for(int j = 0; j < k; j++){
                System.out.print(res[j] + " ");
            }
            System.out.println();
            return;
        }
        for(int t = start; t < n; t++){
            res[i] = arr[t];
            backtrack(i + 1, t + 1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            n = sc.nextInt();
            k = sc.nextInt();
            arr = new int[n];
            res = new int[k];
            for(int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            backtrack(0, 0);
        }
    }
}
