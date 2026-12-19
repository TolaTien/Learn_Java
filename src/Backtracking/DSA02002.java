package Backtracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA02002 {
    static void Try(List<Integer> a){
        if(a.size() > 1){
            List<Integer> next = new ArrayList<>();
            for(int i = 0; i < a.size() - 1; i++){
                next.add(a.get(i) + a.get(i + 1));
            }
            Try(next);
        }
        System.out.print("[");
        for(int i = 0; i < a.size(); i++){
            System.out.print(a.get(i));
            if(i < a.size() - 1) System.out.print(" ");
        }
        System.out.print("] ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            int n = sc.nextInt();
            List<Integer> arr = new ArrayList<>();
            for(int i = 0; i < n; i++){
                arr.add(sc.nextInt());
            }
            Try(arr);
            System.out.println();
        }
    }
}
