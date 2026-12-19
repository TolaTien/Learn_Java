package Backtracking;

import java.util.Scanner;

public class DSA_P023 {
    static int n;
    static int k, cnt;
    static int[] arr;
    static boolean check(int x){
        if(x < 2) return false;
        for(int i = 2; i <= Math.sqrt(x); i++){
            if(x % i == 0) return false;
        }
        return true;
    }
    static void backtrack(int i, int start){
        if(i == k){
            cnt++;
            if(check(cnt)){
                System.out.print(cnt + ": ");
                for(int  x : arr){
                    System.out.print(x + " ");
                }
                System.out.println();
            }
            return;
        }
        for(int j = start; j <= n; j++){
            arr[i] = j;
            backtrack(i+1, j+1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        arr = new int[k];
        backtrack(0, 1);
    }
}
