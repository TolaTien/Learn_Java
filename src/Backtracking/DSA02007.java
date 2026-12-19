// Chưa xong
package Backtracking;

import java.util.Arrays;
import java.util.Scanner;

public class DSA02007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            int n = sc.nextInt();
            char[] s = sc.next().toCharArray();
            Arrays.sort(s);
            for(int i = s.length - 1; i >= 0; i--){
                System.out.print(s[i]);
            }
        }
    }
}
