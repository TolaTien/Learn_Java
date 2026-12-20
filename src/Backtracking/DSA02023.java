package Backtracking;

import java.util.*;

public class DSA02023 {
    static int n, k;
    static String[] s;
    static List<String> list;
    static void backtrack(int i, int start) {
        if(i == k){
            for(String x : s){
                System.out.print(x + " ");
            }
            System.out.println();
            return;
        }
        for(int j = start; j < list.size(); j++){
            s[i] = list.get(j);
            backtrack(i + 1, j + 1);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        k = sc.nextInt();
        Set<String> set = new TreeSet<>();
        for(int i = 0; i < n; i++){
            set.add(sc.next());
        }
        s = new String[k];
        list = new ArrayList<>();
        list.addAll(set);

        backtrack(0,0);
    }
}
