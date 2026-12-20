package Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DSA02036 {
    static int n;
    static int[] arr;
    static List<Integer> list;
    static void backtrack(int i, int sum){
        for(int j = n - 1; j >= i; j--){
            list.add(arr[j]);
            int newSum = sum + arr[j];
            if(newSum % 2 != 0){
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
        while (T --> 0){
            n = sc.nextInt();
            arr = new int[n];
            for(int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            for (int i = 0; i < n / 2; i++) {
                int temp = arr[i];
                arr[i] = arr[n - 1 - i];
                arr[n - 1 - i] = temp;
            }
            list = new ArrayList<>();
            backtrack(0,0);
        }
    }
}
