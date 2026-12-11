package Generation;

import java.util.Scanner;

public class DSA11046 {
    static boolean next(int[] a){
        int i = a.length - 1;
        while (i >=0 && a[i] == 1){
            a[i] = 0;
            i--;
        }
        if(i < 0) return false;
        a[i] = 1;
        return true;
    }
    static void printA(int[] a){
        StringBuilder s = new StringBuilder();
        for(int x : a){
            s.append(x);
        }
        System.out.print( s+ " ");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T --> 0){
            int n = sc.nextInt();
            int[] arr = new int[n];
            while (true){
                printA(arr);
                if(!next(arr)) break;
            }
            System.out.println();
        }

    }
}
