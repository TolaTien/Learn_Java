package Backtracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA02013 {
    static int n, p, s, cnt;
    static int[] arr;
    static List<String> res;
    static void backtrack(int i, int start, int sum ){
        if(i == n){
            if(sum == s){
                StringBuilder sb = new StringBuilder();
                for(int t = 0; t < n; t++){
                    sb.append(arr[t]).append(t == n - 1 ? "" : " ");
                }
                res.add(sb.toString());
            }
            return;
        }
        for(int j = start; j <= s; j++){
            if(sum + j > s) return;
            if(check(j)){
                arr[i] = j;
                backtrack(i + 1, j + 1, sum + j);
            }
        }
    }
    static boolean check(int a){
        if(a < 2)return false;
        for(int i = 2; i *i <= a; i++){
            if(a % i == 0) return  false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            n = sc.nextInt();
            p = sc.nextInt();
            s = sc.nextInt();
            arr = new int[n];
            res = new ArrayList<>();
            backtrack(0, p + 1, 0);
            System.out.println(res.size());
            for(String x : res){
                System.out.println(x);
            }
        }
    }
}
