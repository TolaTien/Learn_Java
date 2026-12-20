package Backtracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Test {
    static int[] fb = new int[30];

    static void Try(int i) {
        fb[0] = 1;
        fb[1] = 1;
        if (i == 30) return;
        fb[i] = fb[i - 1] + fb[i - 2];
        Try(i + 1);
    }
    static boolean next(int[] a, int n, int k){
        int i = a.length - 1;
        while (i >= 0 && a[i] == n - k + i + 1){
            i--;
        }
        if( i < 0) return  false;
        a[i]++;
        for(int j = i + 1; j < k; j++){
            a[j] = a[j - 1] + 1;
        }
        return true;
    }
    static int sum(int[] s){
        int sum = 0;
        for(int x : s){
            sum += x;
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        Try(2);
        while (T --> 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] arr = new int[k];
            for(int i = 0; i < k; i++){
                arr[i] = i + 1;
            }
            int sum1 = sum(arr);
            for(int x : fb){
                if(sum1 == x){
                    for(int t : arr){
                        System.out.print(t + " ");
                    }
                    System.out.println();
                }else {
                    System.out.println(-1);
                }
            }
            while (next(arr, n, k)){
                int sum = sum(arr);
                for(int x : fb){
                    if(sum == x){
                        for(int t : arr){
                            System.out.print(t + " ");
                        }
                        System.out.println();
                    }else {
                        System.out.println(-1);
                    }
                }
            }
        }
    }
}