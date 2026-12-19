package Backtracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DSA02001 {
    static int n;
    static void Try(List<Integer> a){
        if (a.size() == 1) return;
        for(int i = 0; i < a.size() - 1; i++){
            a.set(i, a.get(i) + a.get(i + 1));
        }
        a.remove(a.size() - 1);
        System.out.print("[");
        for(int i = 0; i < a.size(); i++){
            System.out.print(a.get(i));
            if(i < a.size() - 1) System.out.print(" ");
        }
        System.out.print("]" + '\n');
        Try(a);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            n = sc.nextInt();
            List<Integer>  arr = new ArrayList<>();
            for(int i = 0; i < n; i++){
                arr.add(sc.nextInt());
            }
            System.out.print("[");
            for(int i = 0; i < arr.size(); i++){
                System.out.print(arr.get(i));
                if(i < arr.size() - 1) System.out.print(" ");
            }
            System.out.print("]" + '\n');
            Try(arr);
        }
    }
}
