package Backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DSA02045 {
    static void backtrack(char[] a, int start, List<Character> list) {
        for (int i = start; i < a.length; i++) {
            list.add(a[i]);

            for (int j = 0; j < list.size(); j++) {
                System.out.print(list.get(j));
            }
            System.out.print(" ");

            backtrack(a, i + 1, list);
            list.remove(list.size() - 1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            char[] c = sc.next().toCharArray();
            Arrays.sort(c);
            backtrack(c, 0, new ArrayList<>());
            System.out.println();
        }
    }
}