package Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DSA02037 {
    static int n;
    static int[] arr;
    static List<Integer> list;

    static boolean check(int sum) {
        if (sum < 2) return false;
        for (int i = 2; i * i <= sum; i++) {
            if (sum % i == 0) return false;
        }
        return true;
    }

    static void backtrack(int i, int sum){
        for(int j = n - 1; j >= i; j--){
            list.add(arr[j]);
            int newSum = sum + arr[j];
            if(check(newSum)){
                for(int t = 0; t < list.size(); t++){
                    System.out.print(list.get(t) + " ");
                }
                System.out.println();
            }
            backtrack(j+1, newSum);
            list.remove(list.size() - 1);
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            n = sc.nextInt();
            arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            for (int l = 0, r = n - 1; l < r; l++, r--) {
                int tmp = arr[l];
                arr[l] = arr[r];
                arr[r] = tmp;
            }
            list = new ArrayList<>();
            backtrack(0, 0);
        }
    }
}
