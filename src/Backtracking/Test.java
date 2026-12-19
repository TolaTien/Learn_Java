package Backtracking;

import java.util.Scanner;

public class Test {
    static int n;
    static int[] arr;
    static void backtrack(int i){
        if(i == n){
            for(int x : arr){
                System.out.print(x);
            }
            System.out.println();
            return;
        }
        for(int j = 0; j <= 1; j++){
            arr[i] = j;
            backtrack(i+1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        arr = new int[n];
        backtrack(0);
    }
}
