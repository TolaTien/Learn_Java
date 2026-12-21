package Backtracking;

import java.util.Scanner;

public class DSA05009 {
    static int n, target;
    static boolean found;
    static int[] arr;
    static void backtrack(int idx, int sum){
        if(found) return;
        if(sum == target){
            found = true;
            return;
        }
        if(idx == n || sum > target){
            return;
        }
        backtrack(idx + 1, sum + arr[idx]);
        if(!found){
            backtrack(idx + 1, sum);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-->0){
            found = false;
            n = sc.nextInt();
            arr  = new int[n];
            int sum = 0;
            for(int i = 0; i < n; i ++){
                arr[i] = sc.nextInt();
            }
            for(int x : arr){
                sum += x;
            }
            if(sum % 2 != 0){
                System.out.println("NO");
                continue;
            }
            target = sum /2;
            backtrack(0, 0);
            System.out.println(found ? "YES" : "NO");
        }
    }
}
