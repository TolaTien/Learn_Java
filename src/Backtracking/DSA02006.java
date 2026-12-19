package Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DSA02006 {
    static int n, k;
    static int[] a;
    static List<Integer> arr = new ArrayList<>();
    static boolean found;
    static void backtrack(int start,int sum){
        if(sum == k){
            found = true;
            System.out.print("[");
            for(int i = 0; i < arr.size(); i++){
                System.out.print(arr.get(i));
                if(i < arr.size() - 1) System.out.print(" ");
            }
            System.out.print("] ");
            return;
        }
        if(sum > k) return;
        for(int j = start; j < n; j++){
            arr.add(a[j]);
            backtrack(j+ 1, sum + a[j]);
            arr.remove(arr.size() - 1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            n = sc.nextInt();
            k = sc.nextInt();
            a = new int[n];
            found = false;
            for(int i = 0; i < n; i++){
                a[i] =sc.nextInt();
            }
            Arrays.sort(a);
            backtrack(0, 0);
            arr.clear();
            if(!found) System.out.print(-1);System.out.println();
        }
    }
}
