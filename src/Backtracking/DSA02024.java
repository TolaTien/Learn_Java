package Backtracking;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;


public class DSA02024 {
    static int n;
    static int[] a;
    static List<String> kq = new ArrayList<>();

    static void quayLui(int bd, int truoc, int dem, String s) {
        for (int j = bd; j < n; j++) {
            if (a[j] > truoc) {
                String moi = s + " " + a[j];
                if (dem + 1 >= 2) {
                    kq.add(moi.trim());
                }
                quayLui(j + 1, a[j], dem + 1, moi);
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        quayLui(0, 0, 0, "");
        Collections.sort(kq);
        for (String s : kq) {
            System.out.println(s);
        }
    }
}
